package com.example.customer.service;

import com.example.customer.dto.*;
import com.example.customer.entity.Customer;
import com.example.customer.exception.ResourceNotFoundException;
import com.example.customer.exception.ValidationException;
import com.example.customer.kafka.AddressEvent;
import com.example.customer.kafka.AuditEvent;
import com.example.customer.kafka.KafkaProducerService;
import com.example.customer.repository.CustomerRepository;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

/**
 * Implementation of CustomerService. Contains business logic, validations, and
 * mappings.
 */
@Service
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;
	private final KafkaProducerService kafkaProducerService;

	/**
	 * Constructor-based dependency injection.
	 */
	public CustomerServiceImpl(CustomerRepository customerRepository, KafkaProducerService kafkaProducerService) {
		this.customerRepository = customerRepository;
		this.kafkaProducerService = kafkaProducerService;
	}

	/**
	 * Creates a new customer after validating input.
	 */
	@Override
	public CustomerResponseDto createCustomer(CustomerRequestDto requestDto) {

		validateCustomer(requestDto);

		// ✅ Generate requestId (important to track async flow)
		String requestId = java.util.UUID.randomUUID().toString();

		// ✅ Store request temporarily
		pendingRequests.put(requestId, requestDto);

		// ✅ Send address event with requestId
		AddressEvent event = new AddressEvent();
		event.setCity(requestDto.getPermanentAddress().getCity());
		event.setState(requestDto.getPermanentAddress().getState());
		event.setPin(requestDto.getPermanentAddress().getPin());
		event.setType("PERMANENT");

		// ✅ NEW: add requestId
		event.setRequestId(requestId);

		kafkaProducerService.sendAddressEvent(event);

		// ✅ Return acknowledgement (NOT saved yet)
		CustomerResponseDto response = new CustomerResponseDto();
		response.setNotes("Waiting for validation. RequestId: " + requestId);

		return response;
	}

	/**
	 * Fetch customer by ID.
	 */
	@Override
	public CustomerResponseDto getCustomerById(Long id) {

		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

		return mapToResponse(customer);
	}

	/**
	 * Update existing customer.
	 */
	@Override
	public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto dto) {

	    // 1️⃣ Fetch existing customer
	    Customer customer = customerRepository.findById(id)
	        .orElseThrow(() ->
	            new ResourceNotFoundException("Customer not found with id: " + id)
	        );

	    // 2️⃣ Update BASIC fields
	    customer.setFirstName(dto.getFirstName());
	    customer.setLastName(dto.getLastName());
	    customer.setNickName(dto.getNickName());
	    customer.setSex(dto.getSex());
	    customer.setAge(dto.getAge());
	    customer.setQualification(dto.getQualification());
	    customer.setNotes(dto.getNotes());

	    // ✅ Username should NOT change (FK reference)
	    // customer.setUsername(dto.getUsername()); ❌ DO NOT UPDATE

	    // 3️⃣ Update PERMANENT address
	    if (dto.getPermanentAddress() != null) {
	        customer.setPermanentHouseNo(dto.getPermanentAddress().getHouseNo());
	        customer.setPermanentStreet(dto.getPermanentAddress().getStreet());
	        customer.setPermanentLandmark(dto.getPermanentAddress().getLandmark());
	        customer.setPermanentCity(dto.getPermanentAddress().getCity());
	        customer.setPermanentState(dto.getPermanentAddress().getState());
	        customer.setPermanentPin(dto.getPermanentAddress().getPin());
	    }

	    // 4️⃣ Update COMMUNICATION address
	    if (dto.getCommunicationAddress() != null) {
	        customer.setCommunicationHouseNo(dto.getCommunicationAddress().getHouseNo());
	        customer.setCommunicationStreet(dto.getCommunicationAddress().getStreet());
	        customer.setCommunicationLandmark(dto.getCommunicationAddress().getLandmark());
	        customer.setCommunicationCity(dto.getCommunicationAddress().getCity());
	        customer.setCommunicationState(dto.getCommunicationAddress().getState());
	        customer.setCommunicationPin(dto.getCommunicationAddress().getPin());
	    }

	    // 5️⃣ Save updated customer
	    Customer updated = customerRepository.save(customer);

	    // 6️⃣ ✅ AUDIT EVENT FOR MODIFY
	    AuditEvent auditEvent = new AuditEvent();
	    auditEvent.setCustomerId(id);
	    auditEvent.setAction("UPDATE");
	    auditEvent.setTimestamp(Instant.now().toString());
	    auditEvent.setDetails("Customer updated");

	    kafkaProducerService.sendAuditEvent(auditEvent);

	    // 7️⃣ Return response
	    return mapToResponse(updated);
	}

	@Override
	public Customer findByUsername(String username) {
		return customerRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
	}

	/**
	 * Delete customer by ID.
	 */
	@Override
	public void deleteCustomer(Long id) {

	    Customer customer = customerRepository.findById(id)
	            .orElseThrow(() ->
	                new ResourceNotFoundException("Customer not found with id: " + id)
	            );

	    customerRepository.delete(customer);

	    // ✅ ADD THIS AUDIT EVENT
	    AuditEvent auditEvent = new AuditEvent();
	    auditEvent.setCustomerId(id);
	    auditEvent.setAction("DELETE");
	    auditEvent.setTimestamp(Instant.now().toString());
	    auditEvent.setDetails("Customer deleted");

	    kafkaProducerService.sendAuditEvent(auditEvent);
	}

	// ===========================================================
	// ✅ VALIDATION LOGIC
	// ===========================================================

	private void validateCustomer(CustomerRequestDto dto) {

		if (dto.getFirstName() == null || dto.getFirstName().length() > 100) {
			throw new ValidationException("Invalid first name");
		}

		if (dto.getLastName() == null || dto.getLastName().length() > 100) {
			throw new ValidationException("Invalid last name");
		}

		if (dto.getSex() == null || !(dto.getSex().equalsIgnoreCase("M") || dto.getSex().equalsIgnoreCase("F"))) {
			throw new ValidationException("Sex must be M or F");
		}

		if (dto.getAge() == null || dto.getAge() <= 0) {
			throw new ValidationException("Invalid age");
		}

		if (dto.getQualification() == null || dto.getQualification().length() > 100) {
			throw new ValidationException("Invalid qualification");
		}

		if (dto.getUsername() == null) {
			throw new ValidationException("Username is required");
		}

		validateAddress(dto.getPermanentAddress(), "Permanent");
		validateAddress(dto.getCommunicationAddress(), "Communication");
	}

	private void validateAddress(AddressDto address, String type) {

		if (address == null) {
			throw new ValidationException(type + " address is required");
		}

		if (address.getCity() == null || address.getCity().length() > 100) {
			throw new ValidationException(type + " city invalid");
		}

		if (address.getState() == null || address.getState().length() > 100) {
			throw new ValidationException(type + " state invalid");
		}

		if (address.getPin() == null || address.getPin().length() > 250) {
			throw new ValidationException(type + " pin invalid");
		}
	}

	// ===========================================================
	// ✅ MAPPING METHODS
	// ===========================================================

	/**
	 * Converts DTO to Entity.
	 */
	public Customer mapToEntity(CustomerRequestDto dto) {

		Customer customer = new Customer();

		customer.setFirstName(dto.getFirstName());
		customer.setLastName(dto.getLastName());
		customer.setNickName(dto.getNickName());
		customer.setSex(dto.getSex());
		customer.setAge(dto.getAge());
		customer.setQualification(dto.getQualification());
		customer.setUsername(dto.getUsername());

		// Permanent Address
		customer.setPermanentHouseNo(dto.getPermanentAddress().getHouseNo());
		customer.setPermanentStreet(dto.getPermanentAddress().getStreet());
		customer.setPermanentLandmark(dto.getPermanentAddress().getLandmark());
		customer.setPermanentCity(dto.getPermanentAddress().getCity());
		customer.setPermanentState(dto.getPermanentAddress().getState());
		customer.setPermanentPin(dto.getPermanentAddress().getPin());

		// Communication Address
		customer.setCommunicationHouseNo(dto.getCommunicationAddress().getHouseNo());
		customer.setCommunicationStreet(dto.getCommunicationAddress().getStreet());
		customer.setCommunicationLandmark(dto.getCommunicationAddress().getLandmark());
		customer.setCommunicationCity(dto.getCommunicationAddress().getCity());
		customer.setCommunicationState(dto.getCommunicationAddress().getState());
		customer.setCommunicationPin(dto.getCommunicationAddress().getPin());

		customer.setNotes(dto.getNotes());

		return customer;
	}

	/**
	 * Converts Entity to Response DTO.
	 */
	private CustomerResponseDto mapToResponse(Customer customer) {

		AddressDto permanent = new AddressDto();
		permanent.setHouseNo(customer.getPermanentHouseNo());
		permanent.setStreet(customer.getPermanentStreet());
		permanent.setLandmark(customer.getPermanentLandmark());
		permanent.setCity(customer.getPermanentCity());
		permanent.setState(customer.getPermanentState());
		permanent.setPin(customer.getPermanentPin());

		AddressDto communication = new AddressDto();
		communication.setHouseNo(customer.getCommunicationHouseNo());
		communication.setStreet(customer.getCommunicationStreet());
		communication.setLandmark(customer.getCommunicationLandmark());
		communication.setCity(customer.getCommunicationCity());
		communication.setState(customer.getCommunicationState());
		communication.setPin(customer.getCommunicationPin());

		CustomerResponseDto response = new CustomerResponseDto();
		response.setId(customer.getId());
		response.setFirstName(customer.getFirstName());
		response.setLastName(customer.getLastName());
		response.setNickName(customer.getNickName());
		response.setSex(customer.getSex());
		response.setAge(customer.getAge());
		response.setQualification(customer.getQualification());
		response.setUsername(customer.getUsername());
		response.setPermanentAddress(permanent);
		response.setCommunicationAddress(communication);
		response.setNotes(customer.getNotes());

		return response;
	}

	private final Map<String, CustomerRequestDto> pendingRequests = new ConcurrentHashMap<>();

	public CustomerRequestDto getPendingRequest(String requestId) {
		return pendingRequests.get(requestId);
	}

	public void removePendingRequest(String requestId) {
		pendingRequests.remove(requestId);
	}

}
