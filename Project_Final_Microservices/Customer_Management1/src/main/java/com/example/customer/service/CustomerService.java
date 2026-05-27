package com.example.customer.service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.example.customer.dto.CustomerRequestDto;
import com.example.customer.dto.CustomerResponseDto;
import com.example.customer.entity.Customer;

/**
 * Service interface defining customer operations.
 */
public interface CustomerService {

    /**
     * Creates a new customer.
     *
     * @param requestDto customer request data
     * @return saved customer response
     */
    CustomerResponseDto createCustomer(CustomerRequestDto requestDto);

    /**
     * Fetches customer by ID.
     *
     * @param id customer ID
     * @return customer details
     */
    CustomerResponseDto getCustomerById(Long id);

    /**
     * Updates existing customer.
     *
     * @param id customer ID
     * @param requestDto updated data
     * @return updated customer
     */
    CustomerResponseDto updateCustomer(Long id, CustomerRequestDto requestDto);

    /**
     * Deletes customer by ID.
     *
     * @param id customer ID
     */
    void deleteCustomer(Long id);

    Customer findByUsername(String username);
    
    
    
}
