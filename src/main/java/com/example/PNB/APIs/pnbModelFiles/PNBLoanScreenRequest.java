package com.example.PNB.APIs.pnbModelFiles;

import jakarta.validation.constraints.NotBlank;

public class PNBLoanScreenRequest {
	
	
	@NotBlank(message = "Loan type cannot be blank")
    private String loanType;

    @NotBlank(message = "Mobile number cannot be blank")
    private String mobileNumber;

    private String prospectFirstName;
    private String prospectLastName;
    private String permanentAddress;
    private String currentAddress;
    private String panNumber;
    private String aadhaarNumber;
    private String drivingLicense;
    private String voterId;
    private String rationCard;
    private String occupation;

    private byte[] panImage;
    private byte[] aadhaarImage;
    private byte[] drivingLicenseImage;
    private byte[] voterIdImage;
    private byte[] rationCardImage;

    private String otp;

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getProspectFirstName() {
		return prospectFirstName;
	}

	public void setProspectFirstName(String prospectFirstName) {
		this.prospectFirstName = prospectFirstName;
	}

	public String getProspectLastName() {
		return prospectLastName;
	}

	public void setProspectLastName(String prospectLastName) {
		this.prospectLastName = prospectLastName;
	}

	public String getPermanentAddress() {
		return permanentAddress;
	}

	public void setPermanentAddress(String permanentAddress) {
		this.permanentAddress = permanentAddress;
	}

	public String getCurrentAddress() {
		return currentAddress;
	}

	public void setCurrentAddress(String currentAddress) {
		this.currentAddress = currentAddress;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	public String getDrivingLicense() {
		return drivingLicense;
	}

	public void setDrivingLicense(String drivingLicense) {
		this.drivingLicense = drivingLicense;
	}

	public String getVoterId() {
		return voterId;
	}

	public void setVoterId(String voterId) {
		this.voterId = voterId;
	}

	public String getRationCard() {
		return rationCard;
	}

	public void setRationCard(String rationCard) {
		this.rationCard = rationCard;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public byte[] getPanImage() {
		return panImage;
	}

	public void setPanImage(byte[] panImage) {
		this.panImage = panImage;
	}

	public byte[] getAadhaarImage() {
		return aadhaarImage;
	}

	public void setAadhaarImage(byte[] aadhaarImage) {
		this.aadhaarImage = aadhaarImage;
	}

	public byte[] getDrivingLicenseImage() {
		return drivingLicenseImage;
	}

	public void setDrivingLicenseImage(byte[] drivingLicenseImage) {
		this.drivingLicenseImage = drivingLicenseImage;
	}

	public byte[] getVoterIdImage() {
		return voterIdImage;
	}

	public void setVoterIdImage(byte[] voterIdImage) {
		this.voterIdImage = voterIdImage;
	}

	public byte[] getRationCardImage() {
		return rationCardImage;
	}

	public void setRationCardImage(byte[] rationCardImage) {
		this.rationCardImage = rationCardImage;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}
    
    
    

}
