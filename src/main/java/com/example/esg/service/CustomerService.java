package com.example.esg.service;

import com.example.esg.exceptions.CustomerNotFoundException;
import com.example.esg.model.Customer;
import com.example.esg.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> saveCustomers(List<Customer> customers) {
        return customerRepository.saveAll(customers);
    }

    public Customer findCustomer(String customerRef) {
        return customerRepository.findById(customerRef).orElseThrow(() -> new CustomerNotFoundException("Customer not found for ref: " + customerRef));
    }
}
