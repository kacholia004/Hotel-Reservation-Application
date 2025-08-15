package org.example.hotel.service;

import org.example.hotel.model.Customer;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CustomerService {
    private static final CustomerService INSTANCE = new CustomerService();
    private final Map<String, Customer> customers = new HashMap<>(); // email -> customer

    private CustomerService() {}

    public static CustomerService getInstance() { return INSTANCE; }

    public void addCustomer(String email, String firstName, String lastName) {
        String key = normalizeEmail(email);
        if (customers.containsKey(key)) {
            throw new IllegalArgumentException("Customer already exists for email: " + email);
        }
        customers.put(key, new Customer(firstName, lastName, email));
    }

    public Customer getCustomer(String email) {
        return customers.get(normalizeEmail(email));
    }

    public Collection<Customer> getAllCustomers() {
        return Collections.unmodifiableCollection(customers.values());
    }

    private String normalizeEmail(String email) {
        if (email == null) throw new IllegalArgumentException("Email required");
        return email.trim().toLowerCase();
    }
}