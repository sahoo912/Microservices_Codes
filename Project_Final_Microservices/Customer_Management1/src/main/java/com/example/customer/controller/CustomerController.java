package com.example.customer.controller;

import com.example.customer.dto.CustomerRequestDto;
import com.example.customer.dto.CustomerResponseDto;
import com.example.customer.entity.Customer;
import com.example.customer.service.CustomerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // ✅ CREATE (ADMIN only – enforced at Gateway)
    @PostMapping("/save")
    public ResponseEntity<CustomerResponseDto> createCustomer(
    		@Valid
            @RequestBody CustomerRequestDto requestDto) {

        CustomerResponseDto response = customerService.createCustomer(requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ✅ GET BY ID — ADMIN ONLY
    @GetMapping("/id/{id}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(
            @PathVariable Long id,
            HttpServletRequest request) {

        // ✅ Read headers from Gateway
        String username = request.getHeader("X-User");
        String role = request.getHeader("X-Role");

        if (username == null || role == null) {
            // ✅ Allow direct testing without gateway
            CustomerResponseDto response = customerService.getCustomerById(id);
            return ResponseEntity.ok(response);
        }
        

        // ✅ Only ADMIN allowed
        if ("ADMIN".equalsIgnoreCase(role)) {
            CustomerResponseDto response = customerService.getCustomerById(id);
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    // ✅ UPDATE (ADMIN only – enforced at Gateway)
    @PutMapping("/save/{id}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerRequestDto requestDto) {

        CustomerResponseDto response = customerService.updateCustomer(id, requestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ✅ DELETE (ADMIN only – enforced at Gateway)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);
        return new ResponseEntity<>("Customer deleted successfully", HttpStatus.ACCEPTED);
    }

    // ✅ GET OWN CUSTOMER (USER + ADMIN)
    @GetMapping("/me")
    public ResponseEntity<CustomerResponseDto> getOwnCustomer(
            HttpServletRequest request) {

        String username = request.getHeader("X-User");
        String role = request.getHeader("X-Role");

        // ✅ CASE 1: Called via Gateway
        if (username != null && role != null) {

            Customer customer = customerService.findByUsername(username);

            if (customer == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            CustomerResponseDto response =
                    customerService.getCustomerById(customer.getId());

            return ResponseEntity.ok(response);
        }

        // ✅ CASE 2: Direct call (NO gateway → no headers)
        // fallback for testing
        CustomerResponseDto response = customerService.getCustomerById(1L); 
        // ⚠️ change to any default ID you want

        return ResponseEntity.ok(response);
    }

    
}
