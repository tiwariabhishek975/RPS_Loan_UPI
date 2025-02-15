package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;



import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "hl_leads")
public class UserUpdateDetailsL6Entity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @Column(name = "kam_id")
    private Integer kamId;

    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(name = "user_level")
    private String level;

    @Column(name = "user_firstname")
    private String firstname;

    @Column(name = "user_lastname")
    private String lastname;

    @Column(name = "user_dob")
    private String dob;

    @Column(name = "user_gender")
    private String gender;

    @Column(name = "user_fathername")
    private String fathername;

    @Column(name = "user_mothername")
    private String mothername;

    @Column(name = "user_curuserradd")
    private String usercurrAdd;

    @Column(name = "user_currvillage")
    private String currvillage;

    @Column(name = "user_currcity")
    private String currcity;

    @Column(name = "user_currstate")
    private String currstate;

    @Column(name = "user_currpincode")
    private String usercurrpincode;

    @Column(name = "user_peradd")
    private String perAdd;

    @Column(name = "user_pervillage")
    private String perrvillage;

    @Column(name = "user_percity")
    private String percity;

    @Column(name = "user_perstate")
    private String perstate;

    @Column(name = "user_perpincode")
    private String perpincode;

    @Column(name = "user_aadharnum")
    private String aadharnum;

    @Column(name = "user_pannumber")
    private String pannumber;

    @Column(name = "user_dlnumber")
    private String dlnumber;

    @Column(name = "user_voterid_num")
    private String voteridnum;

    @Column(name = "user_officename")
    private String officeName;

    @Column(name = "aadhaar_card_photo", columnDefinition = "TEXT")
    private String aadhaarCardPhoto;

    
    @Column(name = "dl_photo", columnDefinition = "TEXT")
    private String dlPhoto;

    
    @Column(name = "pan_card_photo", columnDefinition = "TEXT")
    private String panCardPhoto;

    
    @Column(name = "ration_card_photo", columnDefinition = "TEXT")
    private String rationCardPhoto;
    
    @Column(name = "voter_id_photo", columnDefinition = "TEXT")
    private String voteridPhoto;

    @Column(name = "occupation_level")
    private String userLevel;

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

    @Column(name = "coapplicant_level")
    private String coApplicantLevel;

    @Column(name = "coapplicant_mobile_number")
    private String coApplicantMobileNumber;

    @Column(name = "coapplicant_fullname")
    private String fullName;

    @Column(name = "relation_with_applicant")
    private String relationWithApplicant;

    @Column(name = "coapplicant_occupation")
    private String occupation;

    @Column(name = "coapplicant_income")
    private Double income;

    @Column(name = "coapplicant_address")
    private String address;

    @Column(name = "coapplicant_village")
    private String village;

    @Column(name = "coapplicant_city")
    private String city;

    @Column(name = "coapplicant_state")
    private String state;

    @Column(name = "asset_level")
    private String assetLevel;

    @Column(name = "asset_address")
    private String assetAddress;

    @Column(name = "asset_village")
    private String assetVillage;

    @Column(name = "asset_city")
    private String assetCity;

    @Column(name = "asset_state")
    private String assetState;

    @Column(name = "builder_name_project_c")
    private String builderNameProjectC;

    @Column(name = "cost_of_home_flat_c")
    private String costOfHomeFlatC;

    @Column(name = "cost_of_land_plot_c")
    private String costOfLandPlotC;

    @Column(name = "cost_of_construction_c")
    private String costOfConstructionC;

    @Column(name = "cost_of_property_c")
    private String costOfPropertyC;

    @Column(name = "outstanding_loan_balance_c")
    private String outstandingLoanBalanceC;

    @Column(name = "start_month_of_current_loan_c")
    private String startMonthOfCurrentLoanC;

    @Column(name = "estimated_market_value_of_property_c")
    private String estimatedMarketValueOfPropertyC;

    @Column(name = "loan_top_up_amount_requested_c")
    private String loanTopUpAmountRequestedC;

    @Column(name = "which_bank_is_the_loan_currently_with_c")
    private String whichBankIsTheLoanCurrentlyWithC;

	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getFathername() {
		return fathername;
	}

	public void setFathername(String fathername) {
		this.fathername = fathername;
	}

	public String getMothername() {
		return mothername;
	}

	public void setMothername(String mothername) {
		this.mothername = mothername;
	}

	public String getUsercurrAdd() {
		return usercurrAdd;
	}

	public void setUsercurrAdd(String usercurrAdd) {
		this.usercurrAdd = usercurrAdd;
	}

	public String getCurrvillage() {
		return currvillage;
	}

	public void setCurrvillage(String currvillage) {
		this.currvillage = currvillage;
	}

	public String getCurrcity() {
		return currcity;
	}

	public void setCurrcity(String currcity) {
		this.currcity = currcity;
	}

	public String getCurrstate() {
		return currstate;
	}

	public void setCurrstate(String currstate) {
		this.currstate = currstate;
	}

	public String getUsercurrpincode() {
		return usercurrpincode;
	}

	public void setUsercurrpincode(String usercurrpincode) {
		this.usercurrpincode = usercurrpincode;
	}

	public String getPerAdd() {
		return perAdd;
	}

	public void setPerAdd(String perAdd) {
		this.perAdd = perAdd;
	}

	public String getPerrvillage() {
		return perrvillage;
	}

	public void setPerrvillage(String perrvillage) {
		this.perrvillage = perrvillage;
	}

	public String getPercity() {
		return percity;
	}

	public void setPercity(String percity) {
		this.percity = percity;
	}

	public String getPerstate() {
		return perstate;
	}

	public void setPerstate(String perstate) {
		this.perstate = perstate;
	}

	public String getPerpincode() {
		return perpincode;
	}

	public void setPerpincode(String perpincode) {
		this.perpincode = perpincode;
	}

	public String getAadharnum() {
		return aadharnum;
	}

	public void setAadharnum(String aadharnum) {
		this.aadharnum = aadharnum;
	}

	public String getPannumber() {
		return pannumber;
	}

	public void setPannumber(String pannumber) {
		this.pannumber = pannumber;
	}

	public String getDlnumber() {
		return dlnumber;
	}

	public void setDlnumber(String dlnumber) {
		this.dlnumber = dlnumber;
	}

	public String getVoteridnum() {
		return voteridnum;
	}

	public void setVoteridnum(String voteridnum) {
		this.voteridnum = voteridnum;
	}

	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	
	
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAadhaarCardPhoto() {
		return aadhaarCardPhoto;
	}

	public void setAadhaarCardPhoto(String aadhaarCardPhoto) {
		this.aadhaarCardPhoto = aadhaarCardPhoto;
	}

	public String getDlPhoto() {
		return dlPhoto;
	}

	public void setDlPhoto(String dlPhoto) {
		this.dlPhoto = dlPhoto;
	}

	public String getPanCardPhoto() {
		return panCardPhoto;
	}

	public void setPanCardPhoto(String panCardPhoto) {
		this.panCardPhoto = panCardPhoto;
	}

	public String getRationCardPhoto() {
		return rationCardPhoto;
	}

	public void setRationCardPhoto(String rationCardPhoto) {
		this.rationCardPhoto = rationCardPhoto;
	}

	public String getUserLevel() {
		return userLevel;
	}

	public void setUserLevel(String userLevel) {
		this.userLevel = userLevel;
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

	public String getCoApplicantLevel() {
		return coApplicantLevel;
	}

	public void setCoApplicantLevel(String coApplicantLevel) {
		this.coApplicantLevel = coApplicantLevel;
	}

	public String getCoApplicantMobileNumber() {
		return coApplicantMobileNumber;
	}

	public void setCoApplicantMobileNumber(String coApplicantMobileNumber) {
		this.coApplicantMobileNumber = coApplicantMobileNumber;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getRelationWithApplicant() {
		return relationWithApplicant;
	}

	public void setRelationWithApplicant(String relationWithApplicant) {
		this.relationWithApplicant = relationWithApplicant;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public Double getIncome() {
		return income;
	}

	public void setIncome(Double income) {
		this.income = income;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getAssetLevel() {
		return assetLevel;
	}

	public void setAssetLevel(String assetLevel) {
		this.assetLevel = assetLevel;
	}

	public String getAssetAddress() {
		return assetAddress;
	}

	public void setAssetAddress(String assetAddress) {
		this.assetAddress = assetAddress;
	}

	public String getAssetVillage() {
		return assetVillage;
	}

	public void setAssetVillage(String assetVillage) {
		this.assetVillage = assetVillage;
	}

	public String getAssetCity() {
		return assetCity;
	}

	public void setAssetCity(String assetCity) {
		this.assetCity = assetCity;
	}

	public String getAssetState() {
		return assetState;
	}

	public void setAssetState(String assetState) {
		this.assetState = assetState;
	}

	public String getBuilderNameProjectC() {
		return builderNameProjectC;
	}

	public void setBuilderNameProjectC(String builderNameProjectC) {
		this.builderNameProjectC = builderNameProjectC;
	}

	public String getCostOfHomeFlatC() {
		return costOfHomeFlatC;
	}

	public void setCostOfHomeFlatC(String costOfHomeFlatC) {
		this.costOfHomeFlatC = costOfHomeFlatC;
	}

	public String getCostOfLandPlotC() {
		return costOfLandPlotC;
	}

	public void setCostOfLandPlotC(String costOfLandPlotC) {
		this.costOfLandPlotC = costOfLandPlotC;
	}

	public String getCostOfConstructionC() {
		return costOfConstructionC;
	}

	public void setCostOfConstructionC(String costOfConstructionC) {
		this.costOfConstructionC = costOfConstructionC;
	}

	public String getCostOfPropertyC() {
		return costOfPropertyC;
	}

	public void setCostOfPropertyC(String costOfPropertyC) {
		this.costOfPropertyC = costOfPropertyC;
	}

	public String getOutstandingLoanBalanceC() {
		return outstandingLoanBalanceC;
	}

	public void setOutstandingLoanBalanceC(String outstandingLoanBalanceC) {
		this.outstandingLoanBalanceC = outstandingLoanBalanceC;
	}

	public String getStartMonthOfCurrentLoanC() {
		return startMonthOfCurrentLoanC;
	}

	public void setStartMonthOfCurrentLoanC(String startMonthOfCurrentLoanC) {
		this.startMonthOfCurrentLoanC = startMonthOfCurrentLoanC;
	}

	public String getEstimatedMarketValueOfPropertyC() {
		return estimatedMarketValueOfPropertyC;
	}

	public void setEstimatedMarketValueOfPropertyC(String estimatedMarketValueOfPropertyC) {
		this.estimatedMarketValueOfPropertyC = estimatedMarketValueOfPropertyC;
	}

	public String getLoanTopUpAmountRequestedC() {
		return loanTopUpAmountRequestedC;
	}

	public void setLoanTopUpAmountRequestedC(String loanTopUpAmountRequestedC) {
		this.loanTopUpAmountRequestedC = loanTopUpAmountRequestedC;
	}

	public String getWhichBankIsTheLoanCurrentlyWithC() {
		return whichBankIsTheLoanCurrentlyWithC;
	}

	public void setWhichBankIsTheLoanCurrentlyWithC(String whichBankIsTheLoanCurrentlyWithC) {
		this.whichBankIsTheLoanCurrentlyWithC = whichBankIsTheLoanCurrentlyWithC;
	}

	public String getVoteridPhoto() {
		return voteridPhoto;
	}

	public void setVoteridPhoto(String voteridPhoto) {
		this.voteridPhoto = voteridPhoto;
	}
    
	
	
    
    
}