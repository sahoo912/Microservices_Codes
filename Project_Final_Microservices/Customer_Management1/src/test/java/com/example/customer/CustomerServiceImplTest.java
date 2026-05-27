package com.example.customer;

import com.example.customer.dto.CustomerRequestDto;
import com.example.customer.dto.CustomerResponseDto;
import com.example.customer.entity.Customer;
import com.example.customer.repository.CustomerRepository;
import com.example.customer.service.CustomerServiceImpl;
import com.example.customer.kafka.KafkaProducerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private KafkaProducerService kafkaProducerService;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private Customer customer;

    @BeforeEach
    void setup() {
        customer = new Customer();
        customer.setId(1L);
        customer.setFirstName("Sai");
        customer.setLastName("Prasad");
        customer.setUsername("testuser");
    }

    // ✅ TEST GET BY ID
    @Test
    void testGetCustomerById_Success() {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        CustomerResponseDto response =
                customerService.getCustomerById(1L);

        assertNotNull(response);
        assertEquals("Sai", response.getFirstName());

        verify(customerRepository, times(1)).findById(1L);
    }

    // ✅ TEST GET BY ID NOT FOUND
    @Test
    void testGetCustomerById_NotFound() {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> customerService.getCustomerById(1L));
    }

    // ✅ TEST UPDATE CUSTOMER
    @Test
    void testUpdateCustomer_Success() {

        CustomerRequestDto dto = new CustomerRequestDto();
        dto.setFirstName("UpdatedName");
        dto.setLastName("UpdatedLast");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        CustomerResponseDto response =
                customerService.updateCustomer(1L, dto);

        assertNotNull(response);

        verify(customerRepository).save(any(Customer.class));
        verify(kafkaProducerService).sendAuditEvent(any());
    }

    // ✅ TEST DELETE CUSTOMER
    @Test
    void testDeleteCustomer_Success() {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        doNothing().when(customerRepository).delete(customer);

        customerService.deleteCustomer(1L);

        verify(customerRepository).delete(customer);
        verify(kafkaProducerService).sendAuditEvent(any());
    }

    // ✅ TEST FIND BY USERNAME
    @Test
    void testFindByUsername() {

        when(customerRepository.findByUsername("testuser"))
                .thenReturn(Optional.of(customer));

        Customer result =
                customerService.findByUsername("testuser");

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
    }
}
