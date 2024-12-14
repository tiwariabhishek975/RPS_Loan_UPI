package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;
import com.example.PNB.APIs.PNBRepository.LeadGenerationRepository;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationResponse;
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
        logger.info("Received request to create lead for User ID: {}", request.getUserId());

        // Check if mobile number already exists
        if (leadGenerationRepository.existsByMobileNumber(request.getMobileNumber())) {
            logger.error("Mobile number {} already exists.", request.getMobileNumber());
            throw new IllegalArgumentException("Mobile number must be unique.");
        }
        
     // Map request to entity
        LeadGenerationEntity lead = new LeadGenerationEntity();
        lead.setUserId(request.getUserId());
        lead.setMobileNumber(request.getMobileNumber());
        lead.setName(request.getName());
        lead.setFullName(request.getFullName());
        lead.setShopName(request.getShopName());
        lead.setShopType(request.getShopType());
        lead.setRevenue(request.getRevenue());
        lead.setAreaRevenue(request.getAreaRevenue());
        lead.setNearbyCompetitorsShops(request.getNearbyCompetitorsShops());
        lead.setShopPhoto(request.getShopPhoto());
        lead.setCustomerPhoto(request.getCustomerPhoto());


     /// Save to database
        LeadGenerationEntity savedLead = leadGenerationRepository.save(lead);
        logger.info("Lead saved successfully with ID: {}", savedLead.getId());

        // Prepare response
        LeadGenerationResponse response = new LeadGenerationResponse();
        response.setId(savedLead.getId());
        response.setMessage("Lead created successfully");

        logger.debug("Response prepared: {}", response);
        return response;
    }

 // Get all leads
    public List<LeadGenerationEntity> getAllLeads() {
        logger.info("Fetching all leads.");
        return leadGenerationRepository.findAll();
    }
}
