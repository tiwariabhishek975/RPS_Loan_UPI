package com.Leadservices.API.services;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.Leadservices.API.entity.UserDemographyL1Entity;
import com.Leadservices.API.exceptions.MobileNumberAlreadyExistsException;
import com.Leadservices.API.model.UserDemographyL1Request;
import com.Leadservices.API.model.UserDemographyL1Response;
import com.Leadservices.API.repository.UserDemographyL1Repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class UserDemographyL1Service {
	private static final Logger logger = LogManager.getLogger(UserDemographyL1Service.class);

    private final UserDemographyL1Repository repository;

    @Autowired
    public UserDemographyL1Service(UserDemographyL1Repository repository) {
        this.repository = repository;
    }

    public UserDemographyL1Response saveUser(UserDemographyL1Request request) {
    	logger.info("Processing user details for mobile number: {}", request.getMobileNumber());
        
    	
    	// Check if the mobile number already exists
        if (repository.findByMobileNumber(request.getMobileNumber()) != null) {
        	logger.warn("Mobile number {} already exists in the database.", request.getMobileNumber());
       	 throw new MobileNumberAlreadyExistsException("Mobile number already exists.");
       }

       
     // Map all request fields to the entity
        UserDemographyL1Entity entity = new UserDemographyL1Entity();
        entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        entity.setLevel(request.getLevel());
        entity.setFirstname(request.getFirstname());
        entity.setLastname(request.getLastname());
        entity.setDob(request.getDob());
        entity.setGender(request.getGender());
        entity.setFathername(request.getFathername());
        entity.setMothername(request.getMothername());
        entity.setUsercurrAdd(request.getUsercurrAdd());
        entity.setCurrvillage(request.getCurrvillage());
        entity.setCurrcity(request.getCurrcity());
        entity.setCurrstate(request.getCurrstate());
        entity.setUsercurrpincode(request.getUsercurrpincode());
        entity.setPerAdd(request.getPerAdd());
        entity.setPerrvillage(request.getPerrvillage());
        entity.setPercity(request.getPercity());
        entity.setPerstate(request.getPerstate());
        entity.setPerpincode(request.getPerpincode());
        entity.setAadharnum(request.getAadharnum());
        entity.setPannumber(request.getPannumber());
        entity.setDlnumber(request.getDlnumber());
        entity.setVoteridnum(request.getVoteridnum());
        entity.setOfficeName(request.getOfficeName());
        entity.setLoantype(request.getLoantype());
         // Save the entity to the repository
            UserDemographyL1Entity savedEntity = repository.save(entity);
            
            
         // Create the response object
            UserDemographyL1Response response = new UserDemographyL1Response();
            response.setMessage("New user created successfully.");
            response.setUser(savedEntity);

            logger.info("User details saved successfully for mobile number: {}", request.getMobileNumber());
            return response;
        }

    
    
  
    
    
}