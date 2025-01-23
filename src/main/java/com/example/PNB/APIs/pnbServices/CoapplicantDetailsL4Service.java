package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.CoapplicantDetailsL4Entity;
import com.example.PNB.APIs.PNBRepository.CoapplicantDetailsL4Repository;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Request;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Response;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class CoapplicantDetailsL4Service {

    private static final Logger logger = LogManager.getLogger(CoapplicantDetailsL4Service.class);

    private final CoapplicantDetailsL4Repository repository;

    @Autowired
    public CoapplicantDetailsL4Service(CoapplicantDetailsL4Repository repository) {
        this.repository = repository;
    }
    @Transactional
    public CoapplicantDetailsL4Entity saveUserDetails(CoapplicantDetailsL4Request request) {
        logger.info("Processing request to create or update co-applicant details for {}");
        
        
        
        CoapplicantDetailsL4Entity entity = new CoapplicantDetailsL4Entity();
        
        //entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        entity.setCoApplicantMobileNumber(request.getCoApplicantMobileNumber());
        entity.setLevel(request.getLevel());
        entity.setFullName(request.getFullName());
        entity.setRelationWithApplicant(request.getRelationWithApplicant());
        entity.setOccupation(request.getOccupation());
        entity.setIncome(request.getIncome());
        entity.setAddress(request.getAddress());
        entity.setVillage(request.getVillage());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        CoapplicantDetailsL4Entity savedEntity = repository.save(entity);
        
        
        CoapplicantDetailsL4Response response = new CoapplicantDetailsL4Response();
        response.setMessage("Coapplicant details saved successfully.");
        response.setCoapplicantDetails(savedEntity);
        logger.info("CoApplicant details saved successfully {}");
        return repository.save(entity);
    }
        

        
}