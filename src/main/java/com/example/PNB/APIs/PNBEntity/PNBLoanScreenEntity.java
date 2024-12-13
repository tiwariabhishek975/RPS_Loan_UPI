package com.example.PNB.APIs.PNBEntity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "loan_screen")
public class PNBLoanScreenEntity {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String loanType; // e.g., Home Loan, Personal Loan, etc.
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

    @Lob
    private byte[] panImage;

    @Lob
    private byte[] aadhaarImage;

    @Lob
    private byte[] drivingLicenseImage;

    @Lob
    private byte[] voterIdImage;

    @Lob
    private byte[] rationCardImage;

    private String mobileNumber;
    private String otp;
    private LocalDateTime otpExpiry;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getLoanType() {
		return loanType;
	}
	public void setLoanType(String loanType) {
		this.loanType = loanType;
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
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public LocalDateTime getOtpExpiry() {
		return otpExpiry;
	}
	public void setOtpExpiry(LocalDateTime otpExpiry) {
		this.otpExpiry = otpExpiry;
	}
    
    
    

}
