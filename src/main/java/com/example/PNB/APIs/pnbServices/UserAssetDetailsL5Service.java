package com.example.PNB.APIs.pnbServices;


import java.time.LocalDateTime;

import javax.transaction.Transactional;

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
    @Transactional 
    public UserAssetDetailsL5Entity saveUserDetails(UserAssetDetailsL5Request request) {
        logger.info("Processing asset details for KAM ID: {}");

        
        UserAssetDetailsL5Entity entity = new UserAssetDetailsL5Entity();
        //entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        
         
        entity.setAddress(request.getAddress());
        entity.setVillage(request.getVillage());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setLevel(request.getLevel());
        
        entity.setCreateDate(LocalDateTime.now());
        entity.setUpdateDate(LocalDateTime.now());
        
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

        //logger.info("Asset details saved successfully for KAM ID: {}", request.getKamId());
        return repository.save(entity);
    }

    
    
    
 
    
    
    
}