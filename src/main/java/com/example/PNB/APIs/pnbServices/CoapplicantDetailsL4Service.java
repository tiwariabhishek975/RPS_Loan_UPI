package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.CoapplicantDetailsL4Entity;
import com.example.PNB.APIs.PNBRepository.CoapplicantDetailsL4Repository;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Request;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Response;

import java.util.Optional;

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

    public CoapplicantDetailsL4Response createOrUpdateCoapplicant(CoapplicantDetailsL4Request request) {
        logger.info("Processing request to create or update co-applicant details for mobile number: {}", request.getMobileNumber());

        Optional<CoapplicantDetailsL4Entity> existingCoapplicant = repository.findByMobileNumber(request.getMobileNumber());
        CoapplicantDetailsL4Response response = new CoapplicantDetailsL4Response();

        if (existingCoapplicant.isPresent()) {
            logger.warn("Mobile number {} already exists.", request.getMobileNumber());
            response.setMessage("Mobile number already exists.");
            response.setCoapplicantDetails(existingCoapplicant.get());
        } else {
            logger.info("Creating new co-applicant details for mobile number: {}", request.getMobileNumber());
            CoapplicantDetailsL4Entity newCoapplicant = new CoapplicantDetailsL4Entity();
            newCoapplicant.setKamId(request.getKamId());
            newCoapplicant.setMobileNumber(request.getMobileNumber());
            newCoapplicant.setName(request.getName());
            newCoapplicant.setRelationWithApplicant(request.getRelationWithApplicant());
            newCoapplicant.setOccupation(request.getOccupation());
            newCoapplicant.setIncome(request.getIncome());
            newCoapplicant.setAddress(request.getAddress());

            CoapplicantDetailsL4Entity savedCoapplicant = repository.save(newCoapplicant);
            response.setMessage("New co-applicant details created successfully.");
            response.setCoapplicantDetails(savedCoapplicant);
            logger.info("Co-applicant details saved successfully for mobile number: {}", request.getMobileNumber());
        }

        return response;
    }
}