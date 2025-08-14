package com.example.esg;

import com.example.esg.model.Customer;
import com.example.esg.repository.CustomerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class IntegrationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private CustomerRepository customerRepository;

    private static Customer customer;
    private static List<Customer> testCustomers;

    @BeforeAll
    public static void setup() {
        customer = new Customer("CR1001", "Acme Corporation", "","", "Burton", "Staffordshire", "UK", "");
        testCustomers = List.of(customer);
    }

    @AfterEach
    public void clearDB() {
        customerRepository.deleteAll();
    }

    @Test
    public void testUploadsToApi() {
        ResponseEntity<Customer[]> response = postCustomersToApi(testCustomers);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().length);
    }

    @Test
    public void testCustomerNotFoundReturns404() {
        ResponseEntity<Map> response = restTemplate.getForEntity("/customers/{ref}", Map.class, "CR1001");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        Map<String, String> body = response.getBody();
        assertEquals("Customer not found for ref: CR1001", body.get("message"));
    }

    @Test
    public void testRetrievalFromApi() {
        postCustomersToApi(testCustomers);

        ResponseEntity<Customer> response = restTemplate.getForEntity("/customers/CR1001", Customer.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        assertThat(response.getBody()).usingRecursiveComparison().isEqualTo(customer);
    }

    private ResponseEntity<Customer[]> postCustomersToApi(List<Customer> customers) {
        return restTemplate.postForEntity("/customers", customers, Customer[].class);
    }
}