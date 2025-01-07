package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;
import com.example.PNB.APIs.PNBRepository.LeadGenerationRepository;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationResponse;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class LeadGenerationService {

    private static final Logger logger = LogManager.getLogger(LeadGenerationService.class);

    @Autowired
    private LeadGenerationRepository  leadGenerationRepository;

 // Create Lead
    public LeadGenerationResponse createLead(LeadGenerationRequest request) {
        logger.info("Creating a new lead for mobile number: {}", request.getMobileNumber());

        if (leadGenerationRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already exists.");
        }
        // Map request to entity
        LeadGenerationEntity entity = new LeadGenerationEntity();
        entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        entity.setName(request.getName());
        entity.setFullName(request.getFullName());
        entity.setShopName(request.getShopName());
        entity.setShopType(request.getShopType());
        entity.setRevenue(request.getRevenue());
        entity.setAreaRevenue(request.getAreaRevenue());
        entity.setNearbyCompetitorsShops(request.getNearbyCompetitorsShops());
        entity.setShopPhoto(request.getShopPhoto());
        entity.setCustomerPhoto(request.getCustomerPhoto());
        entity.setPinCode(request.getPinCode());
        entity.setLatitude(request.getLatitude());
        entity.setLongitude(request.getLongitude());
        entity.setCreateDate(LocalDateTime.now());
        entity.setUpdateDate(LocalDateTime.now());

     /// Save to database
        LeadGenerationEntity savedEntity = leadGenerationRepository.save(entity);

        LeadGenerationResponse response = new LeadGenerationResponse();
        response.setMessage("User Created Successfully");
        response.setId(savedEntity.getId());

        logger.info("Lead created successfully with ID: {}", savedEntity.getId());

        return response;
    }

    // Get all leads by KamId
    public List<LeadGenerationEntity> getLeadsByKamId(Integer kamId) {
        return leadGenerationRepository.findByKamId(kamId);
    }

    // Get leads by date range
    public List<LeadGenerationEntity> getLeadsByKamIdAndDateRange(Integer kamId, LocalDateTime startDate, LocalDateTime endDate) {
        if (kamId == null || startDate == null || endDate == null) {
            throw new IllegalArgumentException("KAM ID, startDate, and endDate must not be null.");
        }

        return leadGenerationRepository.findByKamIdAndCreateDateBetween(kamId, startDate, endDate);
    }    

}
