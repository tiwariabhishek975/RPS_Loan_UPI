package com.example.PNB.APIs.pnbServices;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserAssetDetailsL5Entity;
import com.example.PNB.APIs.PNBRepository.UserAssetDetailsL5Repository;
import com.example.PNB.APIs.pnbModelFiles.UserAssetDetailsL5Request;
import com.example.PNB.APIs.pnbModelFiles.UserAssetDetailsL5Response;

@Service
public class UserAssetDetailsL5Service {

    private static final Logger logger = LogManager.getLogger(UserAssetDetailsL5Service.class);

    private final UserAssetDetailsL5Repository repository;

    @Autowired
    public UserAssetDetailsL5Service(UserAssetDetailsL5Repository repository) {
        this.repository = repository;
    }

    public UserAssetDetailsL5Response saveAssetDetails(UserAssetDetailsL5Request request) {
        logger.info("Processing asset details for mobile number: {}", request.getMobileNumber());

        if (repository.findByMobileNumber(request.getMobileNumber()) != null) {
            logger.warn("Mobile number {} already exists", request.getMobileNumber());
            throw new RuntimeException("Mobile number already exists.");
        }

        UserAssetDetailsL5Entity entity = new UserAssetDetailsL5Entity();
        entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        entity.setFirstName(request.getFirstName());
        entity.setLastName(request.getLastName());
        entity.setEmail(request.getEmail());
        entity.setGender(request.getGender());
        entity.setDateOfBirth(request.getDateOfBirth());
        entity.setAddress(request.getAddress());
        entity.setBuilderNameProjectC(request.getBuilderNameProjectC());
        entity.setCostOfHomeFlatC(request.getCostOfHomeFlatC());
        entity.setCostOfLandPlotC(request.getCostOfLandPlotC());
        entity.setCostOfConstructionC(request.getCostOfConstructionC());
        entity.setCostOfPropertyC(request.getCostOfPropertyC());
        entity.setOutstandingLoanBalanceC(request.getOutstandingLoanBalanceC());
        entity.setStartMonthOfCurrentLoanC(request.getStartMonthOfCurrentLoanC());
        entity.setEstimatedMarketValueOfPropertyC(request.getEstimatedMarketValueOfPropertyC());
        entity.setLoanTopUpAmountRequestedC(request.getLoanTopUpAmountRequestedC());
        entity.setWhichBankIsTheLoanCurrentlyWithC(request.getWhichBankIsTheLoanCurrentlyWithC());

        UserAssetDetailsL5Entity savedEntity = repository.save(entity);

        UserAssetDetailsL5Response response = new UserAssetDetailsL5Response();
        response.setMessage("Asset details saved successfully.");
        response.setAssetDetailsL5(savedEntity);

        logger.info("Asset details saved successfully for mobile number: {}", request.getMobileNumber());
        return response;
    }
}