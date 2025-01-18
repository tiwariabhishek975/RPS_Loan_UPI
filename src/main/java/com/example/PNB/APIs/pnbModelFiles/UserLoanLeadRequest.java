package com.example.PNB.APIs.pnbModelFiles;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserLoanLeadRequest {
	
	
    private Integer kamId;
    private String mobileNumber;
    private String firstname;
    private String lastname;
    private String dob;
    private String gender;
    private String fathername;
    private String mothername;
    private String usercurrAdd;
    private String currvillage;
    private String currcity;
    private String currstate;
    private String usercurrpincode;
    private String perAdd;
    private String perrvillage;
    private String percity;
    private String perstate;
    private String perpincode;
    private String aadharnum;
    private String pannumber;
    private String dlnumber;
    private String voteridnum;
    private String officeName;
   
    
    @JsonProperty("aadhaarCardImage")
    private String aadhaarCardImageBase64;

    
    @JsonProperty("panCardImage")
    private String panCardImageBase64;

    
    @JsonProperty("dlImage")
    private String dlImageBase64;

    
    @JsonProperty("rationCardImage")
    private String rationCardImageBase64;

    
    
    
    
    private String officeEmail;
    private String jobType;
    private Double salary;
    private String designation;
    private String employeeId;
    private Integer workExperienceYears;
    private String companyType;
    private String dateOfJoiningCompany;
    private Double totalExperience;
    private String officeAddress1;
    private String officeCity1;
    private String officeState1;
    private String officeAddress2;
    private String officeCity2;
    private String officeState2;
    private String typeOfEmployment;
    private Double variableIncomeMonthlyIncentive;
    private Double totalEMIsPayPerMonth;
    private String startDateOfCurrentBusinessYear;
    private Double annualBusinessIncome;
    private Double otherIncome;
    private String profession;
    private Double annualProfessionalIncome;
    private Double last2YrsAvgAnnualGrossProfessionalIncome;
    private String coApplicantMobileNumber;
    private String fullName;
    private String relationWithApplicant;
    private String occupation;
    private Double income;
    private String address;
    private String village;
    private String city;
    private String state;
    private String assetAddress;
    private String assetVillage;
    private String assetCity;
    private String assetState;
    private String builderNameProjectC;
    private String costOfHomeFlatC;
    private String costOfLandPlotC;
    private String costOfConstructionC;
    private String costOfPropertyC;
    private String outstandingLoanBalanceC;
    private String startMonthOfCurrentLoanC;
    private String estimatedMarketValueOfPropertyC;
    private String loanTopUpAmountRequestedC;
    private String whichBankIsTheLoanCurrentlyWithC;
    
    
    
    
    
    
    
	public String getAadhaarCardImageBase64() {
		return aadhaarCardImageBase64;
	}
	public void setAadhaarCardImageBase64(String aadhaarCardImageBase64) {
		this.aadhaarCardImageBase64 = aadhaarCardImageBase64;
	}
	public String getPanCardImageBase64() {
		return panCardImageBase64;
	}
	public void setPanCardImageBase64(String panCardImageBase64) {
		this.panCardImageBase64 = panCardImageBase64;
	}
	public String getDlImageBase64() {
		return dlImageBase64;
	}
	public void setDlImageBase64(String dlImageBase64) {
		this.dlImageBase64 = dlImageBase64;
	}
	public String getRationCardImageBase64() {
		return rationCardImageBase64;
	}
	public void setRationCardImageBase64(String rationCardImageBase64) {
		this.rationCardImageBase64 = rationCardImageBase64;
	}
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
    
    
    

}
