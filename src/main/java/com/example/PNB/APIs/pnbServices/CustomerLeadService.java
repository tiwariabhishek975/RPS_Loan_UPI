package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.CustomerLeadEntity;
import com.example.PNB.APIs.PNBRepository.CustomerLeadRepository;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadResponse;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
@Service
public class CustomerLeadService {

	private static final Logger logger = LogManager.getLogger(CustomerLeadService.class);

    @Autowired
    private CustomerLeadRepository customerLeadRepository;

    //Create Customer Lead 
    
    
    public CustomerLeadResponse createLead(CustomerLeadRequest request) {
        logger.info("Creating a new Customer lead by mobile number: {}", request.getMobileNumber());

        if (customerLeadRepository.existsByMobileNumber(request.getMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already exists.");
            
           
            
        }
        
        
     // Map request to entity
        CustomerLeadEntity entity = new CustomerLeadEntity();
        entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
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
        entity.setCreateDate(LocalDateTime.now());
        entity.setUpdateDate(LocalDateTime.now());

        
        
     // Decode Base64 images
        entity.setAddressProofImage(Base64.getDecoder().decode(request.getAddressProofImageBase64()));
        entity.setIdProofImage(Base64.getDecoder().decode(request.getIdProofImageBase64()));
        entity.setAadhaarCardNo(request.getAadhaarCardNo());
        entity.setAadhaarCardImage(Base64.getDecoder().decode(request.getAadhaarCardImageBase64()));
        entity.setPanCardNo(request.getPanCardNo());
        entity.setPanImage(Base64.getDecoder().decode(request.getPanImageBase64()));
        entity.setAssetsDetails(request.getAssetsDetails());
        entity.setAssetsImage(Base64.getDecoder().decode(request.getAssetsImageBase64()));
        entity.setBankAccountNo(request.getBankAccountNo());
        entity.setBankIfscCode(request.getBankIfscCode());
        entity.setBankBranchName(request.getBankBranchName());
        entity.setBankUserName(request.getBankUserName());
        entity.setPeenyDropsStatus(request.getPeenyDropsStatus());
        entity.setEkycStatus(request.getEkycStatus());
        entity.setVkycStatus(request.getVkycStatus());
        entity.setLatitude(request.getLatitude());
        entity.setLongitude(request.getLongitude());

        
        
        
      /// Save to database
        CustomerLeadEntity savedEntity = customerLeadRepository.save(entity);

        CustomerLeadResponse response = new CustomerLeadResponse();
        response.setMessage("User Created Successfully");
        response.setId(savedEntity.getCustomerId());

        logger.info("Retail Customer lead is created successfully with ID: {}", savedEntity.getCustomerId());

        return response;
    }
    
    
    
    
    
 // Get all leads by KamId
    @Transactional
    public List<CustomerLeadEntity> getLeadsByKamId(Integer kamId) {
        return customerLeadRepository.findByKamId(kamId);
    }

        
 // Get leads by date range
    @Transactional
    public List<CustomerLeadEntity> getLeadsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return customerLeadRepository.findByCreateDateBetween(startDate, endDate);
    }

}