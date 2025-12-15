package com.example.Order_Service_System.repository;

import com.example.Order_Service_System.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
