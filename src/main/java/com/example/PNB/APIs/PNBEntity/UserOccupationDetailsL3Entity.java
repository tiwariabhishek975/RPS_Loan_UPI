package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;



import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "hl_leads")
public class UserOccupationDetailsL3Entity {

@Id

@Column(name = "mobile_number", unique = true)
private String mobileNumber;
	
   // @Column(name = "kam_id")
    //private Integer kamId;
	
    @Column(name = "occupation_level")
    private String userLevel;

    @Column(name = "user_officename")
    private String officeName;

    @Column(name = "office_email")
    private String officeEmail;

    @Column(name = "job_type")
    private String jobType;

    @Column(name = "salary")
    private Double salary;

    @Column(name = "designation")
    private String designation;

    @Column(name = "employee_id")
    private String employeeId;

    @Column(name = "work_experience_years")
    private Integer workExperienceYears;

    @Column(name = "company_type")
    private String companyType;

    @Column(name = "date_of_joining_company")
    private String dateOfJoiningCompany;

    @Column(name = "total_experience")
    private Double totalExperience;

    @Column(name = "office_address_1")
    private String officeAddress1;

    @Column(name = "office_city1")
    private String officeCity1;

    @Column(name = "office_state1")
    private String officeState1;

    @Column(name = "office_address_2")
    private String officeAddress2;

    @Column(name = "office_city2")
    private String officeCity2;

    @Column(name = "office_state2")
    private String officeState2;

    @Column(name = "type_of_employment")
    private String typeOfEmployment;

    @Column(name = "variable_income_monthly_incentive")
    private Double variableIncomeMonthlyIncentive;

    @Column(name = "total_emis_pay_per_month")
    private Double totalEMIsPayPerMonth;

    @Column(name = "start_date_of_current_business_year")
    private String startDateOfCurrentBusinessYear;

    @Column(name = "annual_business_income")
    private Double annualBusinessIncome;

    @Column(name = "other_income")
    private Double otherIncome;

    @Column(name = "profession")
    private String profession;

    @Column(name = "annual_professional_income")
    private Double annualProfessionalIncome;

    @Column(name = "last_2_years_avg_annual_gross_professional_income")
    private Double last2YrsAvgAnnualGrossProfessionalIncome;
    
    
    

	

	

	

	

	

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getUserLevel() {
		return userLevel;
	}

	public void setUserLevel(String userLevel) {
		this.userLevel = userLevel;
	}

	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	public String getOfficeEmail() {
		return officeEmail;
	}

	public void setOfficeEmail(String officeEmail) {
		this.officeEmail = officeEmail;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public Integer getWorkExperienceYears() {
		return workExperienceYears;
	}

	public void setWorkExperienceYears(Integer workExperienceYears) {
		this.workExperienceYears = workExperienceYears;
	}

	public String getCompanyType() {
		return companyType;
	}

	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}

	public String getDateOfJoiningCompany() {
		return dateOfJoiningCompany;
	}

	public void setDateOfJoiningCompany(String dateOfJoiningCompany) {
		this.dateOfJoiningCompany = dateOfJoiningCompany;
	}

	public Double getTotalExperience() {
		return totalExperience;
	}

	public void setTotalExperience(Double totalExperience) {
		this.totalExperience = totalExperience;
	}

	public String getOfficeAddress1() {
		return officeAddress1;
	}

	public void setOfficeAddress1(String officeAddress1) {
		this.officeAddress1 = officeAddress1;
	}

	public String getOfficeCity1() {
		return officeCity1;
	}

	public void setOfficeCity1(String officeCity1) {
		this.officeCity1 = officeCity1;
	}

	public String getOfficeState1() {
		return officeState1;
	}

	public void setOfficeState1(String officeState1) {
		this.officeState1 = officeState1;
	}

	public String getOfficeAddress2() {
		return officeAddress2;
	}

	public void setOfficeAddress2(String officeAddress2) {
		this.officeAddress2 = officeAddress2;
	}

	public String getOfficeCity2() {
		return officeCity2;
	}

	public void setOfficeCity2(String officeCity2) {
		this.officeCity2 = officeCity2;
	}

	public String getOfficeState2() {
		return officeState2;
	}

	public void setOfficeState2(String officeState2) {
		this.officeState2 = officeState2;
	}

	public String getTypeOfEmployment() {
		return typeOfEmployment;
	}

	public void setTypeOfEmployment(String typeOfEmployment) {
		this.typeOfEmployment = typeOfEmployment;
	}

	public Double getVariableIncomeMonthlyIncentive() {
		return variableIncomeMonthlyIncentive;
	}

	public void setVariableIncomeMonthlyIncentive(Double variableIncomeMonthlyIncentive) {
		this.variableIncomeMonthlyIncentive = variableIncomeMonthlyIncentive;
	}

	public Double getTotalEMIsPayPerMonth() {
		return totalEMIsPayPerMonth;
	}

	public void setTotalEMIsPayPerMonth(Double totalEMIsPayPerMonth) {
		this.totalEMIsPayPerMonth = totalEMIsPayPerMonth;
	}

	public String getStartDateOfCurrentBusinessYear() {
		return startDateOfCurrentBusinessYear;
	}

	public void setStartDateOfCurrentBusinessYear(String startDateOfCurrentBusinessYear) {
		this.startDateOfCurrentBusinessYear = startDateOfCurrentBusinessYear;
	}

	public Double getAnnualBusinessIncome() {
		return annualBusinessIncome;
	}

	public void setAnnualBusinessIncome(Double annualBusinessIncome) {
		this.annualBusinessIncome = annualBusinessIncome;
	}

	public Double getOtherIncome() {
		return otherIncome;
	}

	public void setOtherIncome(Double otherIncome) {
		this.otherIncome = otherIncome;
	}

	public String getProfession() {
		return profession;
	}

	public void setProfession(String profession) {
		this.profession = profession;
	}

	public Double getAnnualProfessionalIncome() {
		return annualProfessionalIncome;
	}

	public void setAnnualProfessionalIncome(Double annualProfessionalIncome) {
		this.annualProfessionalIncome = annualProfessionalIncome;
	}

	public Double getLast2YrsAvgAnnualGrossProfessionalIncome() {
		return last2YrsAvgAnnualGrossProfessionalIncome;
	}

	public void setLast2YrsAvgAnnualGrossProfessionalIncome(Double last2YrsAvgAnnualGrossProfessionalIncome) {
		this.last2YrsAvgAnnualGrossProfessionalIncome = last2YrsAvgAnnualGrossProfessionalIncome;
	}
    
    
    
}