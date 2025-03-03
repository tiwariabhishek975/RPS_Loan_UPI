// RewardTransactionRepository.java
package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PNB.APIs.PNBEntity.RewardTransaction;

public interface RewardTransactionRepository extends JpaRepository<RewardTransaction, Long> {
    // Changed to use Integer type for tranId
	//private Long transactionId;
    boolean existsByTransaction_TransactionId(Long transactionId);
    //public Long getTransactionId() {
    //return transactionId;
    
}