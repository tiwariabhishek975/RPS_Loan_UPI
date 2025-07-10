package com.Leadservices.API.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UpiTransactionEntity;

@Repository
public interface UpiTransactionRepository extends JpaRepository<UpiTransactionEntity, Long> {
	
	 Optional<UpiTransactionEntity> findByMobilenumber(String mobilenumber);	 
	 Optional<UpiTransactionEntity> findByTranxIdAndMerchantId(String tranxId, String merchantId);	 
	 Optional<UpiTransactionEntity> findByTranxId(String tranxId); // ✅ Required for callback service
	 Optional<UpiTransactionEntity> findFirstByUserid(Long userId);
	 
	 
	 @Query("SELECT COUNT(t) FROM UpiTransactionEntity t WHERE t.userid = :userId AND t.createdAt BETWEEN :start AND :end")
	    Long countTransactions(Long userId, LocalDateTime start, LocalDateTime end);

	    @Query("SELECT SUM(t.amount) FROM UpiTransactionEntity t WHERE t.userid = :userId AND t.createdAt BETWEEN :start AND :end")
	    Long sumTransactionAmount(Long userId, LocalDateTime start, LocalDateTime end);

	    @Query("SELECT t.merchantId, t.storeId, COUNT(t), SUM(t.amount) " +
	           "FROM UpiTransactionEntity t WHERE t.userid = :userId AND t.createdAt BETWEEN :start AND :end " +
	           "GROUP BY t.merchantId, t.storeId")
	    List<Object[]> findGroupedMerchantTransactions(Long userId, LocalDateTime start, LocalDateTime end);
}
	 
	 

