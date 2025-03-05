// RewardTransactionRepository.java
package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PNB.APIs.PNBEntity.RewardTransaction;

public interface RewardTransactionRepository extends JpaRepository<RewardTransaction, Long> {
    boolean existsByTransactionId(Long transactionId); // Simplified check
}