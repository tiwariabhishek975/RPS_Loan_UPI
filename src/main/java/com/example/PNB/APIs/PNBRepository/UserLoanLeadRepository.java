package com.example.PNB.APIs.PNBRepository;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UserLoanLeadEntity;

@Repository
public interface UserLoanLeadRepository extends JpaRepository<UserLoanLeadEntity, Long> {
	
	boolean existsByMobileNumber(String mobileNumber);
	
	List<UserLoanLeadEntity> findByKamId(Integer kamId);
	
	List<UserLoanLeadEntity> findByKamIdAndCreateDateBetween(Integer kamId, LocalDateTime startDate, LocalDateTime endDate);
}