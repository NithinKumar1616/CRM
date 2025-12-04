package com.trasng.customer.repository;

import com.trasng.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByStatus(String status);
    List<Customer> findByRegion(String region);
}




