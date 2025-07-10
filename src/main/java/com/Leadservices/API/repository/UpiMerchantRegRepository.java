package com.Leadservices.API.repository;

import java.time.LocalDate;
import java.util.Optional;



import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UpiMerchantRegEntity;
import com.Leadservices.API.entity.UpiTransactionEntity;
import com.Leadservices.API.entity.UserMasterEntity;

@Repository
public interface UpiMerchantRegRepository extends JpaRepository<UpiMerchantRegEntity, Long> {	
	Optional<UpiMerchantRegEntity> findByMobilenumber_MobileNo(String mobilenumber);
	
	@Query("SELECT m FROM UpiMerchantRegEntity m WHERE m.mobilenumber.mobileNo = :mobileNo")
	Optional<UpiMerchantRegEntity> findByMobileNo(@Param("mobileNo") String mobileNo);
	
	Page<UpiMerchantRegEntity> findAll(Pageable pageable);
	Optional<UpiMerchantRegEntity> findByMobilenumber(UserMasterEntity mobilenumber);
	Optional<UpiMerchantRegEntity> findByStoreId(String storeId);
	Optional<UpiMerchantRegEntity> findBystaticQrCodeIdAndMerchantId(String staticQrCodeId, String merchantId);
	Optional<UpiMerchantRegEntity> findByMerchantIdAndStoreId(String merchantId, String storeId);
	//Optional<UpiMerchantRegEntity> findByUserid(Integer userId);
	Optional<UpiMerchantRegEntity> findByUseridAndMobilenumber_MobileNo(Long userId, String mobileNo);
	
	
	@Query("SELECT COUNT(m) FROM UpiMerchantRegEntity m WHERE m.userid = :userId AND m.regestrationDate BETWEEN :start AND :end")
    Long countByUserIdAndRegistrationDateRange(Long userId, LocalDate start, LocalDate end);
	
	
		
}
	
	
	

	
	



