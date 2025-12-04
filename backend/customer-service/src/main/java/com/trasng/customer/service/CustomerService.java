package com.trasng.customer.service;

import com.trasng.customer.entity.Customer;
import com.trasng.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EventPublisher eventPublisher;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Transactional
    public Customer createCustomer(Customer customer) {
        Customer saved = customerRepository.save(customer);
        eventPublisher.publishCustomerCreated(saved);
        return saved;
    }

    public void seedCustomers(List<Customer> customers) {
        customerRepository.saveAll(customers);
    }
}




