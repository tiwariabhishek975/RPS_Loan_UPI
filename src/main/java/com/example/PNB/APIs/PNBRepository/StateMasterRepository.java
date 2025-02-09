package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PNB.APIs.PNBEntity.StateMasterEntity;

public interface StateMasterRepository extends JpaRepository<StateMasterEntity, Integer> {
    
    // Custom query to find the state name by state ID
    Optional<StateMasterEntity> findByStateId(Integer stateId);
    
}