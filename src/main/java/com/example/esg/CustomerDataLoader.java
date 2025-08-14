package com.example.esg;

import com.example.esg.model.Customer;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.InputStreamReader;
import java.util.List;

public class CustomerDataLoader {

    public List<Customer> readCsvAndTransformToCustomers(String fileName) {
        return new CsvToBeanBuilder<Customer>(
                new InputStreamReader(CustomerDataLoader.class.getResourceAsStream(fileName)))
                .withType(Customer.class)
                .build()
                .parse();
    }
}
