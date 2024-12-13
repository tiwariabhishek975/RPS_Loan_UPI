package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.LeadReportingEntity;
import com.example.PNB.APIs.PNBRepository.LeadReportingRepository;
import com.example.PNB.APIs.pnbModelFiles.LeadReportingRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadReportingResponse;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class LeadReportingService {

    private static final Logger logger = LogManager.getLogger(LeadReportingService.class);

    @Autowired
    private LeadReportingRepository leadReportingRepository;

    // Create Lead
    public LeadReportingResponse createLead(LeadReportingRequest request) {
        logger.info("Received request to create lead with mobile number: {}", request.getMobileNumber());

        // Check if mobile number already exists
        if (leadReportingRepository.existsByMobileNumber(request.getMobileNumber())) {
            logger.error("Mobile number {} already exists in the database.", request.getMobileNumber());
            throw new IllegalArgumentException("Mobile number must be unique.");
        }
        
     // Create LeadReporting entity and save
        LeadReportingEntity lead = new LeadReportingEntity();
        lead.setMobileNumber(request.getMobileNumber());
        lead.setName(request.getName());
        lead.setFullName(request.getFullName());
        lead.setShopName(request.getShopName());
        lead.setShopType(request.getShopType());
        lead.setRevenue(request.getRevenue());
        lead.setAreaRevenue(request.getAreaRevenue());
        lead.setNearbyCompetitorsShops(request.getNearbyCompetitorsShops());

     // Save the lead using the repository
        LeadReportingEntity savedLead = leadReportingRepository.save(lead);
        logger.info("Lead saved successfully with ID: {}", savedLead.getId());

        // Prepare response
        LeadReportingResponse response = new LeadReportingResponse();
        response.setMessage("Lead created successfully");
        response.setId(savedLead.getId());
        logger.debug("Response prepared: {}", response);

        return response;
    }
    
    // Get all leads
    public List<LeadReportingEntity> getAllLeads() {
        logger.info("Fetching all leads from the database.");
        return leadReportingRepository.findAll();
    }
}
