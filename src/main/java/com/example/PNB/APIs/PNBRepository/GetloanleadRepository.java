package com.example.PNB.APIs.PNBRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.GetloanleadEntity;

@Repository
public interface GetloanleadRepository extends JpaRepository<GetloanleadEntity, Long> { 
	
	
	// Find by KAM ID
    List<GetloanleadEntity> findByKamId(Integer kamId);

 // Find by KAM ID and Date Range
    List<GetloanleadEntity> findByKamIdAndCreateDateBetween(Integer kamId, LocalDateTime startDate, LocalDateTime endDate);


}
