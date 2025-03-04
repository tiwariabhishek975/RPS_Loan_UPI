package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

