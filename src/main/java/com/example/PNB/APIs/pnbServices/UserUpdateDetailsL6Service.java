package com.example.PNB.APIs.pnbServices;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserUpdateDetailsL6Entity;
import com.example.PNB.APIs.PNBRepository.UserUpdateDetailsL6Repository;
import com.example.PNB.APIs.pnbModelFiles.UserUpdateDetailsL6Request;
import com.example.PNB.APIs.pnbModelFiles.UserUpdateDetailsL6Response;

@Service
public class UserUpdateDetailsL6Service {

    private static final Logger logger = LogManager.getLogger(UserUpdateDetailsL6Service.class);

    private final UserUpdateDetailsL6Repository repository;

    @Autowired
    public UserUpdateDetailsL6Service(UserUpdateDetailsL6Repository repository) {
        this.repository = repository;
    }

    
    
    
    // Update user details
    public UserUpdateDetailsL6Response updateUserDetails(UserUpdateDetailsL6Request request) {
        logger.info("Processing update for mobile number: {}", request.getMobileNumber());

        UserUpdateDetailsL6Entity entity = repository.findByMobileNumber(request.getMobileNumber());
        if (entity == null) {
            logger.error("User not found for mobile number: {}", request.getMobileNumber());
            throw new RuntimeException("User not found.");
        }

        // Update all fields from the request
        entity.setCustomerFirstName(request.getCustomerFirstName());
        entity.setMiddleName(request.getMiddleName());
        entity.setLastName(request.getLastName());
        entity.setDob(request.getDob());
        entity.setAadhaarNumber(request.getAadhaarNumber());
        entity.setPan(request.getPan());
        entity.setPermAddress(request.getPermAddress());
        entity.setPermAddress1(request.getPermAddress1());
        entity.setPermAddress2(request.getPermAddress2());
        entity.setPermCity(request.getPermCity());
        entity.setPermDistrict(request.getPermDistrict());
        entity.setPermState(request.getPermState());
        entity.setPermPincode(request.getPermPincode());
        entity.setCurrAddress(request.getCurrAddress());
        entity.setCurrAddress1(request.getCurrAddress1());
        entity.setCurrAddress2(request.getCurrAddress2());
        entity.setCurrCity(request.getCurrCity());
        entity.setCurrDistrict(request.getCurrDistrict());
        entity.setCurrState(request.getCurrState());
        entity.setCurrPincode(request.getCurrPincode());
        entity.setEmpType(request.getEmpType());
        entity.setGender(request.getGender());
        entity.setNatureLoan(request.getNatureLoan());
        entity.setRelations(request.getRelations());
        entity.setCustomerType(request.getCustomerType());
        entity.setPrimaryCustomer(request.getPrimaryCustomer());
        entity.setProductType(request.getProductType());
        entity.setAddressProof(request.getAddressProof());
        entity.setIdProof(request.getIdProof());
        entity.setAadhaarCardImage(request.getAadhaarCardNo());
        entity.setPanCardNo(request.getPanCardNo());
        entity.setAssetsDetails(request.getAssetsDetails());
        entity.setBankAccountNo(request.getBankAccountNo());
        entity.setBankIfscCode(request.getBankIfscCode());
        entity.setBankBranchName(request.getBankBranchName());
        entity.setBankUserName(request.getBankUserName());
        entity.setPeenyDropsStatus(request.getPeenyDropsStatus());
        entity.setEkycStatus(request.getEkycStatus());
        entity.setVkycStatus(request.getVkycStatus());

        repository.save(entity);

        UserUpdateDetailsL6Response response = new UserUpdateDetailsL6Response();
        response.setMessage("User details updated successfully.");
        response.setUpdatedDetails(entity);

        logger.info("Update successful for mobile number: {}", request.getMobileNumber());
        return response;
    }

    // Fetch user details
    public UserUpdateDetailsL6Response getUserDetails(String mobileNumber) {
        logger.info("Fetching details for mobile number: {}", mobileNumber);

        UserUpdateDetailsL6Entity entity = repository.findByMobileNumber(mobileNumber);
        if (entity == null) {
            logger.error("User not found for mobile number: {}", mobileNumber);
            throw new RuntimeException("User not found.");
        }

        UserUpdateDetailsL6Response response = new UserUpdateDetailsL6Response();
        response.setMessage("User details fetched successfully.");
        response.setUpdatedDetails(entity);

        logger.info("Details fetched successfully for mobile number: {}", mobileNumber);
        return response;
    }
}

