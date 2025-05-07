package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UpiTransactionEntity;

@Repository
public interface UpiTransactionRepository extends JpaRepository<UpiTransactionEntity, Long> {
	
	
	 Optional<UpiTransactionEntity> findByMobilenumber(String mobilenumber);

	 //Optional<UpiTransactionEntity> findByMobilenumberAndStaticQr(String mobilenumber, String staticQr);
	 
	 Optional<UpiTransactionEntity> findByTranxIdAndMerchant_BankMerchantId(String qrCodeId, String merchantId);
	 
	 //Optional<UpiTransactionEntity> findByTranxIdAndMerchant_BankMerchantId(String tranxId, String merchantId);
	 
	 
	 Optional<UpiTransactionEntity> findTopByMobilenumberAndMerchantIdOrderByCreatedAtDesc(String mobileNumber, String merchantId);
	 Optional<UpiTransactionEntity> findByTranxId(String tranxId); // ✅ Required for callback service

	 
}
	 
	 

