package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.PNBProductEntity;

@Repository
public interface PNBProductRepository extends JpaRepository<PNBProductEntity, Long> {
    
}
