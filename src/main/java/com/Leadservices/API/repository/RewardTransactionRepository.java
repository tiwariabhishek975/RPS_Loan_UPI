// RewardTransactionRepository.java
package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.RewardTransaction;

public interface RewardTransactionRepository extends JpaRepository<RewardTransaction, Long> {
    boolean existsByTransactionId(Long transactionId); // Simplified check
}