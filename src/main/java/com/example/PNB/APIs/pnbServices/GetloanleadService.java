package com.example.PNB.APIs.pnbServices;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.GetloanleadEntity;
import com.example.PNB.APIs.PNBRepository.GetloanleadRepository;

@Service
public class GetloanleadService {
	
	private final GetloanleadRepository getloanleadRepository;

    @Autowired
    public GetloanleadService(GetloanleadRepository getloanleadRepository) {
        this.getloanleadRepository = getloanleadRepository;
    }
	
    
 // Get loan leads by KAM ID
    public List<GetloanleadEntity> getLoanLeadByKamId(Integer kamId) {
        if (kamId == null) {
            throw new IllegalArgumentException("KAM ID must not be null.");
        }
        return getloanleadRepository.findByKamId(kamId);
    }

    
    
 // Get leads by KAM ID and Date Range
    public List<GetloanleadEntity> getLeadsByKamIdAndDateRange(Integer kamId, LocalDateTime startDate, LocalDateTime endDate) {
        if (kamId == null || startDate == null || endDate == null) {
            throw new IllegalArgumentException("KAM ID, startDate, and endDate must not be null.");
        }

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date.");
        }

       

        return getloanleadRepository.findByKamIdAndCreateDateBetween(kamId, startDate, endDate);
    }  

	
	

}
