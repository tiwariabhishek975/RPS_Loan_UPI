package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.CustomerLeadEntity;
import com.example.PNB.APIs.PNBRepository.CustomerLeadRepository;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadResponse;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
@Service
public class CustomerLeadService {

	private static final Logger logger = LogManager.getLogger(CustomerLeadService.class);

    @Autowired
    private CustomerLeadRepository customerLeadRepository;

    public CustomerLeadResponse createCustomerLead(CustomerLeadRequest request) {
        byte[] addressProofImage = null;
        byte[] idProofImage = null;
        byte[] aadhaarCardImage = null;
        byte[] panImage = null;
        byte[] assetsImage = null;

        // Validate and decode base64-encoded image strings only if they are not null or empty
        if (request.getAddressProofImageBase64() != null && !request.getAddressProofImageBase64().isEmpty()) {
            addressProofImage = Base64.getDecoder().decode(request.getAddressProofImageBase64());
        }

        if (request.getIdProofImageBase64() != null && !request.getIdProofImageBase64().isEmpty()) {
            idProofImage = Base64.getDecoder().decode(request.getIdProofImageBase64());
        }

        if (request.getAadhaarCardImageBase64() != null && !request.getAadhaarCardImageBase64().isEmpty()) {
            aadhaarCardImage = Base64.getDecoder().decode(request.getAadhaarCardImageBase64());
        }

        if (request.getPanImageBase64() != null && !request.getPanImageBase64().isEmpty()) {
            panImage = Base64.getDecoder().decode(request.getPanImageBase64());
        }

        if (request.getAssetsImageBase64() != null && !request.getAssetsImageBase64().isEmpty()) {
            assetsImage = Base64.getDecoder().decode(request.getAssetsImageBase64());
        }

     // Map the request data to the entity
        CustomerLeadEntity entity = new CustomerLeadEntity();
        entity.setCustomerFirstName(request.getCustomerFirstName());
        entity.setMiddleName(request.getMiddleName());
        entity.setLastName(request.getLastName());
        entity.setDob(request.getDob());
        entity.setMobileNumber(request.getMobileNumber());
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
        entity.setAddressProofImage(addressProofImage);
        entity.setIdProofImage(idProofImage);
        entity.setAadhaarCardNo(request.getAadhaarCardNo());
        entity.setAadhaarCardImage(aadhaarCardImage);
        entity.setPanCardNo(request.getPanCardNo());
        entity.setPanImage(panImage);
        entity.setAssetsDetails(request.getAssetsDetails());
        entity.setAssetsImage(assetsImage);
        entity.setBankAccountNo(request.getBankAccountNo());
        entity.setBankIfscCode(request.getBankIfscCode());
        entity.setBankBranchName(request.getBankBranchName());
        entity.setBankUserName(request.getBankUserName());
        entity.setPeenyDropsStatus(request.getPeenyDropsStatus());
        entity.setEkycStatus(request.getEkycStatus());
        entity.setVkycStatus(request.getVkycStatus());
        entity.setLatitude(request.getLatitude());
        entity.setLongitude(request.getLongitude());

        // Save the entity to the repository
        CustomerLeadEntity savedEntity = customerLeadRepository.save(entity);

        // Prepare the response
        CustomerLeadResponse response = new CustomerLeadResponse();
        response.setMessage("Customer Created Successfully");
        response.setId(savedEntity.getCustomerId());

        return response;
    }

  /*  public CustomerLeadResponse getCustomerLeadByMobileNumber(String mobileNumber) {
        CustomerLeadEntity entity = customerLeadRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new IllegalArgumentException("Customer lead not found for mobile number: " + mobileNumber));

        CustomerLeadResponse response = new CustomerLeadResponse();
        response.setId(entity.getCustomerId());
        response.setCustomerFirstName(entity.getCustomerFirstName());
        response.setMiddleName(entity.getMiddleName());
        response.setLastName(entity.getLastName());
        response.setDob(entity.getDob());
        response.setMobileNumber(entity.getMobileNumber());
        response.setAadhaarNumber(entity.getAadhaarNumber());
        response.setPan(entity.getPan());
        response.setPermAddress(entity.getPermAddress());
        response.setPermAddress1(entity.getPermAddress1());
        response.setPermAddress2(entity.getPermAddress2());
        response.setPermCity(entity.getPermCity());
        response.setPermDistrict(entity.getPermDistrict());
        response.setPermState(entity.getPermState());
        response.setPermPincode(entity.getPermPincode());
        response.setCurrAddress(entity.getCurrAddress());
        response.setCurrAddress1(entity.getCurrAddress1());
        response.setCurrAddress2(entity.getCurrAddress2());
        response.setCurrCity(entity.getCurrCity());
        response.setCurrDistrict(entity.getCurrDistrict());
        response.setCurrState(entity.getCurrState());
        response.setCurrPincode(entity.getCurrPincode());
        response.setEmpType(entity.getEmpType());
        response.setGender(entity.getGender());
        response.setNatureLoan(entity.getNatureLoan());
        response.setRelations(entity.getRelations());
        response.setCustomerType(entity.getCustomerType());
        response.setPrimaryCustomer(entity.getPrimaryCustomer());
        response.setProductType(entity.getProductType());
        response.setAddressProof(entity.getAddressProof());
        response.setIdProof(entity.getIdProof());
        response.setAddressProofImage(entity.getAddressProofImage());
        response.setIdProofImage(entity.getIdProofImage());
        response.setAadhaarCardNo(entity.getAadhaarCardNo());
        response.setAadhaarCardImage(entity.getAadhaarCardImage());
        response.setPanCardNo(entity.getPanCardNo());
        response.setPanImage(entity.getPanImage());
        response.setAssetsDetails(entity.getAssetsDetails());
        response.setAssetsImage(entity.getAssetsImage());
        response.setBankAccountNo(entity.getBankAccountNo());
        response.setBankIfscCode(entity.getBankIfscCode());
        response.setBankBranchName(entity.getBankBranchName());
        response.setBankUserName(entity.getBankUserName());
        response.setPeenyDropsStatus(entity.getPeenyDropsStatus());
        response.setEkycStatus(entity.getEkycStatus());
        response.setVkycStatus(entity.getVkycStatus());
        response.setLatitude(entity.getLatitude());
        response.setLongitude(entity.getLongitude());
        

        response.setMessage("Customer Lead Found");
        return response;
    }*/
    
    
    public List<CustomerLeadResponse> getAllCustomerLeads() {
        List<CustomerLeadEntity> entities = customerLeadRepository.findAll();

        return entities.stream().map(entity -> {
            CustomerLeadResponse response = new CustomerLeadResponse();
            response.setId(entity.getCustomerId());
            response.setCustomerFirstName(entity.getCustomerFirstName());
            response.setMiddleName(entity.getMiddleName());
            response.setLastName(entity.getLastName());
            response.setDob(entity.getDob());
            response.setMobileNumber(entity.getMobileNumber());
            response.setAadhaarNumber(entity.getAadhaarNumber());
            response.setPan(entity.getPan());
            response.setPermAddress(entity.getPermAddress());
            response.setPermAddress1(entity.getPermAddress1());
            response.setPermAddress2(entity.getPermAddress2());
            response.setPermCity(entity.getPermCity());
            response.setPermDistrict(entity.getPermDistrict());
            response.setPermState(entity.getPermState());
            response.setPermPincode(entity.getPermPincode());
            response.setCurrAddress(entity.getCurrAddress());
            response.setCurrAddress1(entity.getCurrAddress1());
            response.setCurrAddress2(entity.getCurrAddress2());
            response.setCurrCity(entity.getCurrCity());
            response.setCurrDistrict(entity.getCurrDistrict());
            response.setCurrState(entity.getCurrState());
            response.setCurrPincode(entity.getCurrPincode());
            response.setEmpType(entity.getEmpType());
            response.setGender(entity.getGender());
            response.setNatureLoan(entity.getNatureLoan());
            response.setRelations(entity.getRelations());
            response.setCustomerType(entity.getCustomerType());
            response.setPrimaryCustomer(entity.getPrimaryCustomer());
            response.setProductType(entity.getProductType());
            response.setAddressProof(entity.getAddressProof());
            response.setIdProof(entity.getIdProof());
            response.setAddressProofImage(entity.getAddressProofImage());
            response.setIdProofImage(entity.getIdProofImage());
            response.setAadhaarCardNo(entity.getAadhaarCardNo());
            response.setAadhaarCardImage(entity.getAadhaarCardImage());
            response.setPanCardNo(entity.getPanCardNo());
            response.setPanImage(entity.getPanImage());
            response.setAssetsDetails(entity.getAssetsDetails());
            response.setAssetsImage(entity.getAssetsImage());
            response.setBankAccountNo(entity.getBankAccountNo());
            response.setBankIfscCode(entity.getBankIfscCode());
            response.setBankBranchName(entity.getBankBranchName());
            response.setBankUserName(entity.getBankUserName());
            response.setPeenyDropsStatus(entity.getPeenyDropsStatus());
            response.setEkycStatus(entity.getEkycStatus());
            response.setVkycStatus(entity.getVkycStatus());
            response.setLatitude(entity.getLatitude());
            response.setLongitude(entity.getLongitude());
            response.setMessage("Customer Lead Retrieved");

            return response;
        }).collect(Collectors.toList());
    }


}