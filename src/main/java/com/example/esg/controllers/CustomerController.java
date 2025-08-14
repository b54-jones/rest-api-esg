package com.example.esg.controllers;

import com.example.esg.model.Customer;
import com.example.esg.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<List<Customer>> saveCustomers(@RequestBody List<Customer> customers) {
        return ResponseEntity.ok(customerService.saveCustomers(customers));
    }

    @GetMapping("/{ref}")
    public ResponseEntity<Customer> getCustomerByRef(@PathVariable String ref) {
        return ResponseEntity.ok(customerService.findCustomer(ref));
    }

}
