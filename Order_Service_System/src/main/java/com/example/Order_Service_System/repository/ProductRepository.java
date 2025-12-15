package com.example.Order_Service_System.repository;

import com.example.Order_Service_System.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
