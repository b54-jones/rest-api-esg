package com.example.esg;

import com.example.esg.exceptions.CustomerNotFoundException;
import com.example.esg.model.Customer;
import com.example.esg.repository.CustomerRepository;
import com.example.esg.service.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTests {
    @InjectMocks
    private CustomerService customerService;

    @Mock
    private CustomerRepository customerRepository;

    private Customer testCustomer;

    @BeforeEach
    void setup() {
        testCustomer = new Customer("CR1001", "Acme Corporation", "","", "Burton", "Staffordshire", "UK", "");
    }

    @Test
    public void testCustomerNotFoundThrowsException() {
        when(customerRepository.findById("CR1001")).thenReturn(Optional.empty());
        Exception exception = assertThrows(CustomerNotFoundException.class, () -> customerService.findCustomer("CR1001"));

        assertEquals(exception.getMessage(), "Customer not found for ref: CR1001");
    }

    @Test
    public void testSaveCustomer() {
        List<Customer> customers = List.of(testCustomer);

        customerService.saveCustomers(customers);

        verify(customerRepository).saveAll(customers);
    }

    @Test
    public void testFindCustomer() {
        when(customerRepository.findById("CR1001")).thenReturn(Optional.of(testCustomer));

        Customer customer = customerService.findCustomer("CR1001");

        assertEquals(customer, testCustomer);
    }
}
