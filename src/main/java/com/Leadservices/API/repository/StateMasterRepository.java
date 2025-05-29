package com.Leadservices.API.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.StateMasterEntity;

public interface StateMasterRepository extends JpaRepository<StateMasterEntity, Integer> {
    
    // Custom query to find the state name by state ID
    Optional<StateMasterEntity> findByStateId(Integer stateId);
    
}