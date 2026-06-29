package com.rehaan.OrderApp.repository;

import com.rehaan.OrderApp.model.Order;
import com.rehaan.OrderApp.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByStatus(
            OrderStatus status);

    List<Order> findByCustomer_Name(
            String name);
}