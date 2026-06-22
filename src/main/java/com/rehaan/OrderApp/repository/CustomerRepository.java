package com.rehaan.OrderApp.repository;

import com.rehaan.OrderApp.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}