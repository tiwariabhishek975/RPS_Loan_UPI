package com.example.PNB.APIs.pnbServices;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserOccupationDetailsL3Entity;
import com.example.PNB.APIs.PNBRepository.UserOccupationDetailsL3Repository;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Request;



@Service
public class UserOccupationDetailsL3Service {
	
    private final UserOccupationDetailsL3Repository repository;
    @Autowired
    public UserOccupationDetailsL3Service(UserOccupationDetailsL3Repository repository) {
        this.repository = repository;
    }
    @Transactional
    public UserOccupationDetailsL3Entity saveUserDetails(UserOccupationDetailsL3Request request) {
    	
    	
    	
        UserOccupationDetailsL3Entity entity = new UserOccupationDetailsL3Entity();

        // Mapping request to entity
        //entity.setKamId(request.getKamId());
        entity.setMobileNumber(request.getMobileNumber());
        entity.setUserLevel(request.getUserLevel());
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

        return repository.save(entity);
    }
}
