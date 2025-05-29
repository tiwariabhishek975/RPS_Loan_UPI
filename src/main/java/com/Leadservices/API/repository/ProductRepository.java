package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

