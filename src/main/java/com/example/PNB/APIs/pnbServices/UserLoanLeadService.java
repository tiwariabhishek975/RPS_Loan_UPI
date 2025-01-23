package com.example.PNB.APIs.pnbServices;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.PNB.APIs.PNBEntity.UserLoanLeadEntity;
import com.example.PNB.APIs.PNBRepository.UserLoanLeadRepository;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadResponse;

@Service
@Transactional
public class UserLoanLeadService {
    private static final Logger logger = LogManager.getLogger(UserLoanLeadService.class);
    private final UserLoanLeadRepository repository;

    @Autowired
    public UserLoanLeadService(UserLoanLeadRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public UserLoanLeadResponse saveUser(UserLoanLeadRequest request) {
        logger.info("Processing user details for mobile number: {}", request.getMobileNumber());

        if (repository.existsByMobileNumber(request.getMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already exists.");
        }

        UserLoanLeadEntity entity = new UserLoanLeadEntity();
        entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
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
        
        entity.setOfficeEmail(request.getOfficeEmail());
        entity.setJobType(request.getJobType());
        entity.setSalary(request.getSalary());
        entity.setDesignation(request.getDesignation());
        entity.setEmployeeId(request.getEmployeeId());
        entity.setWorkExperienceYears(request.getWorkExperienceYears());
        entity.setCompanyType(request.getCompanyType());
        entity.setDateOfJoiningCompany(request.getDateOfJoiningCompany());
        entity.setTotalExperience(request.getTotalExperience());
        entity.setOfficeAddress1(request.getOfficeAddress1());
        entity.setOfficeCity1(request.getOfficeCity1());
        entity.setOfficeState1(request.getOfficeState1());
        entity.setOfficeAddress2(request.getOfficeAddress2());
        entity.setOfficeCity2(request.getOfficeCity2());
        entity.setOfficeState2(request.getOfficeState2());
        entity.setTypeOfEmployment(request.getTypeOfEmployment());
        entity.setVariableIncomeMonthlyIncentive(request.getVariableIncomeMonthlyIncentive());
        entity.setTotalEMIsPayPerMonth(request.getTotalEMIsPayPerMonth());
        entity.setStartDateOfCurrentBusinessYear(request.getStartDateOfCurrentBusinessYear());
        entity.setAnnualBusinessIncome(request.getAnnualBusinessIncome());
        entity.setOtherIncome(request.getOtherIncome());
        entity.setProfession(request.getProfession());
        entity.setAnnualProfessionalIncome(request.getAnnualProfessionalIncome());
        entity.setLast2YrsAvgAnnualGrossProfessionalIncome(request.getLast2YrsAvgAnnualGrossProfessionalIncome());

        entity.setCoApplicantMobileNumber(request.getCoApplicantMobileNumber());
        entity.setFullName(request.getFullName());
        entity.setRelationWithApplicant(request.getRelationWithApplicant());
        entity.setOccupation(request.getOccupation());
        entity.setIncome(request.getIncome());
        entity.setAddress(request.getAddress());
        entity.setVillage(request.getVillage());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        
        
        entity.setAssetAddress(request.getAssetAddress());
        entity.setAssetVillage(request.getAssetVillage());
        entity.setAssetCity(request.getAssetCity());
        entity.setAssetState(request.getAssetState());
        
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
       
        
     // Decode and handle errors for each Base64 string
        entity.setAadhaarCardPhoto(decodeBase64(request.getAadhaarCardPhoto()));
        entity.setDlPhoto(decodeBase64(request.getDlPhoto()));
        entity.setPanCardPhoto(decodeBase64(request.getPanCardPhoto()));
        entity.setRationCardPhoto(decodeBase64(request.getRationCardPhoto()));
        UserLoanLeadEntity savedEntity = repository.save(entity);

        UserLoanLeadResponse response = new UserLoanLeadResponse();
        response.setMessage("New user created successfully.");
        response.setUser(savedEntity);

        logger.info("User details saved successfully for mobile number: {}", request.getMobileNumber());
        return response;
    }
    
    
    private byte[] decodeBase64(String base64String) {
        if (base64String == null || base64String.trim().isEmpty()) {
            return null;
        }
        try {
            return Base64.getDecoder().decode(base64String);
        } catch (IllegalArgumentException e) {
            // Log the error and return null to avoid crashing the application
            System.err.println("Invalid Base64 input: " + base64String);
            return null;
        }
    }
    
    
    
 // Get all leads by KamId
    public List<UserLoanLeadEntity> getLeadsByKamId(Integer kamId) {
        return repository.findByKamId(kamId);
    }

    
 // Get leads by date range
    @Transactional
    public List<UserLoanLeadEntity> getLeadsByKamIdAndDateRange(Integer kamId, LocalDateTime startDate, LocalDateTime endDate) {
        if (kamId == null || startDate == null || endDate == null) {
            throw new IllegalArgumentException("KAM ID, startDate, and endDate must not be null.");
        }

        return repository.findByKamIdAndCreateDateBetween(kamId, startDate, endDate);
    }  

    

   
}