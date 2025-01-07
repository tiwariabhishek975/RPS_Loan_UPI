package com.example.PNB.APIs.pnbServices;

import java.util.Optional;

import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserUpdateDetailsL6Entity;
import com.example.PNB.APIs.PNBRepository.UserUpdateDetailsL6Repository;

@Service
public class UserUpdateDetailsL6Service {

    private static final Logger logger = LogManager.getLogger(UserUpdateDetailsL6Service.class);

    private final UserUpdateDetailsL6Repository repository;

    @Autowired
    public UserUpdateDetailsL6Service(UserUpdateDetailsL6Repository repository) {
        this.repository = repository;
    }
    @Transactional
    public UserUpdateDetailsL6Entity updateUserDetails(Integer kamId, String mobileNumber, UserUpdateDetailsL6Entity updatedDetails) {
        logger.info("Updating user details for kamId: {} and mobileNumber: {}", kamId, mobileNumber);

        UserUpdateDetailsL6Entity existingUser = repository.findByKamIdAndMobileNumber(kamId, mobileNumber)
                .orElseThrow(() -> {
                    logger.error("User with kamId: {} and mobileNumber: {} not found.", kamId, mobileNumber);
                    return new IllegalArgumentException("User with the provided kamId and mobile number does not exist.");
                });

        // Update fields using a helper method
        updateEntityFields(existingUser, updatedDetails);

        return repository.save(existingUser);
    }
    
    
    @Transactional
    public Optional<UserUpdateDetailsL6Entity> getUserDetailsByMobileNumber(String mobileNumber) {
        logger.info("Fetching user details for mobileNumber: {}", mobileNumber);
        return repository.findByMobileNumber(mobileNumber);
    }

    private void updateEntityFields(UserUpdateDetailsL6Entity existingUser, UserUpdateDetailsL6Entity updatedDetails) {
    	if (updatedDetails.getLevel() != null) existingUser.setLevel(updatedDetails.getLevel());
        if (updatedDetails.getFirstname() != null) existingUser.setFirstname(updatedDetails.getFirstname());
        if (updatedDetails.getLastname() != null) existingUser.setLastname(updatedDetails.getLastname());
        if (updatedDetails.getDob() != null) existingUser.setDob(updatedDetails.getDob());
        if (updatedDetails.getGender() != null) existingUser.setGender(updatedDetails.getGender());
        if (updatedDetails.getFathername() != null) existingUser.setFathername(updatedDetails.getFathername());
        if (updatedDetails.getMothername() != null) existingUser.setMothername(updatedDetails.getMothername());
        if (updatedDetails.getUsercurrAdd() != null) existingUser.setUsercurrAdd(updatedDetails.getUsercurrAdd());
        if (updatedDetails.getCurrvillage() != null) existingUser.setCurrvillage(updatedDetails.getCurrvillage());
        if (updatedDetails.getCurrcity() != null) existingUser.setCurrcity(updatedDetails.getCurrcity());
        if (updatedDetails.getCurrstate() != null) existingUser.setCurrstate(updatedDetails.getCurrstate());
        if (updatedDetails.getUsercurrpincode() != null) existingUser.setUsercurrpincode(updatedDetails.getUsercurrpincode());
        if (updatedDetails.getPerAdd() != null) existingUser.setPerAdd(updatedDetails.getPerAdd());
        if (updatedDetails.getPerrvillage() != null) existingUser.setPerrvillage(updatedDetails.getPerrvillage());
        if (updatedDetails.getPercity() != null) existingUser.setPercity(updatedDetails.getPercity());
        if (updatedDetails.getPerstate() != null) existingUser.setPerstate(updatedDetails.getPerstate());
        if (updatedDetails.getPerpincode() != null) existingUser.setPerpincode(updatedDetails.getPerpincode());
        if (updatedDetails.getAadharnum() != null) existingUser.setAadharnum(updatedDetails.getAadharnum());
        if (updatedDetails.getPannumber() != null) existingUser.setPannumber(updatedDetails.getPannumber());
        if (updatedDetails.getDlnumber() != null) existingUser.setDlnumber(updatedDetails.getDlnumber());
        if (updatedDetails.getVoteridnum() != null) existingUser.setVoteridnum(updatedDetails.getVoteridnum());
        if (updatedDetails.getOfficeName() != null) existingUser.setOfficeName(updatedDetails.getOfficeName());
        if (updatedDetails.getAadhaarCardPhoto() != null) existingUser.setAadhaarCardPhoto(updatedDetails.getAadhaarCardPhoto());
        if (updatedDetails.getDlPhoto() != null) existingUser.setDlPhoto(updatedDetails.getDlPhoto());
        if (updatedDetails.getPanCardPhoto() != null) existingUser.setPanCardPhoto(updatedDetails.getPanCardPhoto());
        if (updatedDetails.getRationCardPhoto() != null) existingUser.setRationCardPhoto(updatedDetails.getRationCardPhoto());
        if (updatedDetails.getUserLevel() != null) existingUser.setUserLevel(updatedDetails.getUserLevel());
        if (updatedDetails.getOfficeEmail() != null) existingUser.setOfficeEmail(updatedDetails.getOfficeEmail());
        if (updatedDetails.getJobType() != null) existingUser.setJobType(updatedDetails.getJobType());
        if (updatedDetails.getSalary() != null) existingUser.setSalary(updatedDetails.getSalary());
        if (updatedDetails.getDesignation() != null) existingUser.setDesignation(updatedDetails.getDesignation());
        if (updatedDetails.getEmployeeId() != null) existingUser.setEmployeeId(updatedDetails.getEmployeeId());
        if (updatedDetails.getWorkExperienceYears() != null) existingUser.setWorkExperienceYears(updatedDetails.getWorkExperienceYears());
        if (updatedDetails.getCompanyType() != null) existingUser.setCompanyType(updatedDetails.getCompanyType());
        if (updatedDetails.getDateOfJoiningCompany() != null) existingUser.setDateOfJoiningCompany(updatedDetails.getDateOfJoiningCompany());
        if (updatedDetails.getTotalExperience() != null) existingUser.setTotalExperience(updatedDetails.getTotalExperience());
        if (updatedDetails.getOfficeAddress1() != null) existingUser.setOfficeAddress1(updatedDetails.getOfficeAddress1());
        if (updatedDetails.getOfficeCity1() != null) existingUser.setOfficeCity1(updatedDetails.getOfficeCity1());
        if (updatedDetails.getOfficeState1() != null) existingUser.setOfficeState1(updatedDetails.getOfficeState1());
        if (updatedDetails.getOfficeAddress2() != null) existingUser.setOfficeAddress2(updatedDetails.getOfficeAddress2());
        if (updatedDetails.getOfficeCity2() != null) existingUser.setOfficeCity2(updatedDetails.getOfficeCity2());
        if (updatedDetails.getOfficeState2() != null) existingUser.setOfficeState2(updatedDetails.getOfficeState2());
        if (updatedDetails.getTypeOfEmployment() != null) existingUser.setTypeOfEmployment(updatedDetails.getTypeOfEmployment());
        if (updatedDetails.getVariableIncomeMonthlyIncentive() != null) existingUser.setVariableIncomeMonthlyIncentive(updatedDetails.getVariableIncomeMonthlyIncentive());
        if (updatedDetails.getTotalEMIsPayPerMonth() != null) existingUser.setTotalEMIsPayPerMonth(updatedDetails.getTotalEMIsPayPerMonth());
        if (updatedDetails.getStartDateOfCurrentBusinessYear() != null) existingUser.setStartDateOfCurrentBusinessYear(updatedDetails.getStartDateOfCurrentBusinessYear());
        if (updatedDetails.getAnnualBusinessIncome() != null) existingUser.setAnnualBusinessIncome(updatedDetails.getAnnualBusinessIncome());
        if (updatedDetails.getOtherIncome() != null) existingUser.setOtherIncome(updatedDetails.getOtherIncome());
        if (updatedDetails.getProfession() != null) existingUser.setProfession(updatedDetails.getProfession());
        if (updatedDetails.getAnnualProfessionalIncome() != null) existingUser.setAnnualProfessionalIncome(updatedDetails.getAnnualProfessionalIncome());
        if (updatedDetails.getLast2YrsAvgAnnualGrossProfessionalIncome() != null) 
            existingUser.setLast2YrsAvgAnnualGrossProfessionalIncome(updatedDetails.getLast2YrsAvgAnnualGrossProfessionalIncome());
        if (updatedDetails.getCoApplicantLevel() != null) existingUser.setCoApplicantLevel(updatedDetails.getCoApplicantLevel());
        if (updatedDetails.getCoApplicantMobileNumber() != null) existingUser.setCoApplicantMobileNumber(updatedDetails.getCoApplicantMobileNumber());
        if (updatedDetails.getFullName() != null) existingUser.setFullName(updatedDetails.getFullName());
        if (updatedDetails.getRelationWithApplicant() != null) existingUser.setRelationWithApplicant(updatedDetails.getRelationWithApplicant());
        if (updatedDetails.getOccupation() != null) existingUser.setOccupation(updatedDetails.getOccupation());
        if (updatedDetails.getIncome() != null) existingUser.setIncome(updatedDetails.getIncome());
        if (updatedDetails.getAddress() != null) existingUser.setAddress(updatedDetails.getAddress());
        if (updatedDetails.getVillage() != null) existingUser.setVillage(updatedDetails.getVillage());
        if (updatedDetails.getCity() != null) existingUser.setCity(updatedDetails.getCity());
        if (updatedDetails.getState() != null) existingUser.setState(updatedDetails.getState());
        if (updatedDetails.getAssetLevel() != null) existingUser.setAssetLevel(updatedDetails.getAssetLevel());
        if (updatedDetails.getAssetAddress() != null) existingUser.setAssetAddress(updatedDetails.getAssetAddress());
        if (updatedDetails.getAssetVillage() != null) existingUser.setAssetVillage(updatedDetails.getAssetVillage());
        if (updatedDetails.getAssetCity() != null) existingUser.setAssetCity(updatedDetails.getAssetCity());
        if (updatedDetails.getAssetState() != null) existingUser.setAssetState(updatedDetails.getAssetState());
        if (updatedDetails.getBuilderNameProjectC() != null) existingUser.setBuilderNameProjectC(updatedDetails.getBuilderNameProjectC());
        if (updatedDetails.getCostOfHomeFlatC() != null) existingUser.setCostOfHomeFlatC(updatedDetails.getCostOfHomeFlatC());
        if (updatedDetails.getCostOfLandPlotC() != null) existingUser.setCostOfLandPlotC(updatedDetails.getCostOfLandPlotC());
        if (updatedDetails.getCostOfConstructionC() != null) existingUser.setCostOfConstructionC(updatedDetails.getCostOfConstructionC());
        if (updatedDetails.getCostOfPropertyC() != null) existingUser.setCostOfPropertyC(updatedDetails.getCostOfPropertyC());
        if (updatedDetails.getOutstandingLoanBalanceC() != null) existingUser.setOutstandingLoanBalanceC(updatedDetails.getOutstandingLoanBalanceC());
        if (updatedDetails.getStartMonthOfCurrentLoanC() != null) existingUser.setStartMonthOfCurrentLoanC(updatedDetails.getStartMonthOfCurrentLoanC());
        if (updatedDetails.getEstimatedMarketValueOfPropertyC() != null) existingUser.setEstimatedMarketValueOfPropertyC(updatedDetails.getEstimatedMarketValueOfPropertyC());
        if (updatedDetails.getLoanTopUpAmountRequestedC() != null) existingUser.setLoanTopUpAmountRequestedC(updatedDetails.getLoanTopUpAmountRequestedC());
        if (updatedDetails.getWhichBankIsTheLoanCurrentlyWithC() != null) existingUser.setWhichBankIsTheLoanCurrentlyWithC(updatedDetails.getWhichBankIsTheLoanCurrentlyWithC());
    }
}