package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UpiTransactionEntity;

@Repository
public interface UpiTransactionRepository extends JpaRepository<UpiTransactionEntity, Long> {
	
	 Optional<UpiTransactionEntity> findByMobilenumber(String mobilenumber);	 
	 Optional<UpiTransactionEntity> findByTranxIdAndMerchantId(String tranxId, String merchantId);	 
	 Optional<UpiTransactionEntity> findByTranxId(String tranxId); // ✅ Required for callback service
	 Optional<UpiTransactionEntity> findFirstByUserid(Integer userId);
}
	 
	 

