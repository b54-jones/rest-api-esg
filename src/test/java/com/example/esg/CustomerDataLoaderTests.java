package com.example.esg;

import com.example.esg.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerDataLoaderTests {

    private List<Customer> testCustomers;

    @BeforeEach
    public void setup() {
        CustomerDataLoader customerDataLoader = new CustomerDataLoader();
        testCustomers = customerDataLoader.readCsvAndTransformToCustomers("/testdata.csv");
    }

    @Test
    public void testLoadsCorrectNumberOfRecords() {
        assertEquals(7, testCustomers.size());
    }

    @Test
    public void testLoadsCorrectDataForFirstRow() {
        Customer customer = testCustomers.get(0);
        assertEquals("CR1001", customer.getCustomerRef());
        assertEquals("Acme Corporation", customer.getCustomerName());
        assertEquals("123 Industrial Park", customer.getAddressLine1());
        assertEquals("Unit 45", customer.getAddressLine2());
        assertEquals("Manchester", customer.getTown());
        assertEquals("Lancashire", customer.getCounty());
        assertEquals("United Kingdom", customer.getCountry());
        assertEquals("M1 1AB", customer.getPostcode());
    }
}
