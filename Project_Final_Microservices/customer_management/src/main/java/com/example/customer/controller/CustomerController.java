package com.example.customer.controller;

import com.example.customer.dto.CustomerRequestDto;
import com.example.customer.dto.CustomerResponseDto;
import com.example.customer.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Customer APIs.
 */
@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * Create Customer
     * Endpoint: POST /cms/save
     *
     * @param requestDto customer request
     * @return created customer
     */
    @PostMapping("/save")
    public ResponseEntity<CustomerResponseDto> createCustomer(
            @RequestBody CustomerRequestDto requestDto) {

        CustomerResponseDto response = customerService.createCustomer(requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201
    }

    /**
     * Get Customer by ID
     * Endpoint: GET /cms/{id}
     *
     * @param id customer id
     * @return customer details
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(
            @PathVariable Long id) {

        CustomerResponseDto response = customerService.getCustomerById(id);

        return new ResponseEntity<>(response, HttpStatus.OK); // 200
    }

    /**
     * Update Customer
     * Endpoint: PUT /cms/save/{id}
     *
     * @param id customer id
     * @param requestDto updated data
     * @return updated customer
     */
    @PutMapping("/save/{id}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerRequestDto requestDto) {

        CustomerResponseDto response = customerService.updateCustomer(id, requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201 (your requirement)
    }

    /**
     * Delete Customer
     * Endpoint: DELETE /cms/delete/{id}
     *
     * @param id customer id
     * @return success message
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return new ResponseEntity<>("Customer deleted successfully", HttpStatus.ACCEPTED); // 202
    }
}
