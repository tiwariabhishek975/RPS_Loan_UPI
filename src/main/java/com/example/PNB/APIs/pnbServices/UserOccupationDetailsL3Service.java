package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserOccupationDetailsL3Entity;
import com.example.PNB.APIs.PNBRepository.UserOccupationDetailsL3Repository;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Request;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class UserOccupationDetailsL3Service {

	private static final Logger logger = LogManager.getLogger(UserOccupationDetailsL3Service.class);

    private final UserOccupationDetailsL3Repository repository;

    @Autowired
    public UserOccupationDetailsL3Service(UserOccupationDetailsL3Repository repository) {
        this.repository = repository;
    }

    public UserOccupationDetailsL3Response saveEmploymentDetails(UserOccupationDetailsL3Request request) {
        logger.info("Processing employment details for mobile number: {}", request.getMobileNumber());

        if (repository.findByMobileNumber(request.getMobileNumber()) != null) {
            logger.warn("Mobile number {} already exists", request.getMobileNumber());
            throw new RuntimeException("Mobile number already exists.");
        }

        UserOccupationDetailsL3Entity entity = new UserOccupationDetailsL3Entity();
        entity.setMobileNumber(request.getMobileNumber());
        entity.setKamId(request.getKamId());
        entity.setOfficeName(request.getOfficeName());
        entity.setOfficeAddress(request.getOfficeAddress());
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
        entity.setOfficeAddress2(request.getOfficeAddress2());
        entity.setOfficeState(request.getOfficeState());
        entity.setOfficeCity(request.getOfficeCity());
        entity.setTypeOfEmployment(request.getTypeOfEmployment());
        entity.setVariableIncomeMonthlyIncentive(request.getVariableIncomeMonthlyIncentive());
        entity.setTotalEMIsPayPerMonth(request.getTotalEMIsPayPerMonth());
        entity.setStartDateOfCurrentBusinessYear(request.getStartDateOfCurrentBusinessYear());
        entity.setAnnualBusinessIncome(request.getAnnualBusinessIncome());
        entity.setOtherIncome(request.getOtherIncome());
        entity.setProfession(request.getProfession());
        entity.setAnnualProfessionalIncome(request.getAnnualProfessionalIncome());
        entity.setLast2YrsAvgAnnualGrossProfessionalIncome(request.getLast2YrsAvgAnnualGrossProfessionalIncome());

        UserOccupationDetailsL3Entity savedEntity = repository.save(entity);

        UserOccupationDetailsL3Response response = new UserOccupationDetailsL3Response();
        response.setMessage("Employment details saved successfully.");
        response.setEmploymentDetails(savedEntity);
        logger.info("Employment details saved successfully for mobile number: {}", request.getMobileNumber());
        return response;
    }
}