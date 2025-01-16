package com.example.PNB.APIs.pnbServices;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.PNB.APIs.PNBEntity.LoanLeadEntity;
import com.example.PNB.APIs.PNBRepository.LoanLeadRepository;

@Service
public class LoanLeadService {

    private final LoanLeadRepository loanLeadRepository;

    @Autowired
    public LoanLeadService(LoanLeadRepository loanLeadRepository) {
        this.loanLeadRepository = loanLeadRepository;
    }

    // Get loan leads by KAM ID
    public List<LoanLeadEntity> getLoanLeadByKamId(Integer kamId) {
        if (kamId == null) {
            throw new IllegalArgumentException("KAM ID must not be null.");
        }
        return loanLeadRepository.findByKamId(kamId);
    }

 // Get leads by KAM ID and Date Range
    public List<LoanLeadEntity> getLeadsByKamIdAndDateRange(Integer kamId, LocalDateTime startDate, LocalDateTime endDate) {
        if (kamId == null || startDate == null || endDate == null) {
            throw new IllegalArgumentException("KAM ID, startDate, and endDate must not be null.");
        }

        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date.");
        }

        System.out.println("KAM ID: " + kamId);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);

        return loanLeadRepository.findByKamIdAndCreateDateBetween(kamId, startDate, endDate);
    }  



}