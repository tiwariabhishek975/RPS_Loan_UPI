package com.example.PNB.APIs.PNBRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UpiTransactionEntity;

@Repository
public interface UpiTransactionRepository extends JpaRepository<UpiTransactionEntity, Long> {
	
	 Optional<UpiTransactionEntity> findByMobilenumber(String mobilenumber);	 
	 Optional<UpiTransactionEntity> findByTranxIdAndMerchantId(String tranxId, String merchantId);	 
	 Optional<UpiTransactionEntity> findByTranxId(String tranxId); // ✅ Required for callback service
	 @Query("SELECT t FROM UpiTransactionEntity t " +
	           "JOIN t.merchant m " +
	           "JOIN m.mobilenumber u " +
	           "WHERE t.userid = :userId " +
	           "AND u.mobileNo = :mobilenumber " +
	           "AND t.qrType = 'DYNAMIC' " +
	           "ORDER BY t.createdAt DESC")
	 List<UpiTransactionEntity> findLatestDynamicQrByUserIdAndMobileNumber(
	            @Param("userId") Integer userId,
	            @Param("mobilenumber") String mobilenumber,
	            Pageable pageable);
}
	 
	 

