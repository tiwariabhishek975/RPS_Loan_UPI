package com.example.PNB.APIs.pnbModelFiles;

public class UserDemographyIDDetailsL2Request {

	
	 private String mobileNumber;
	
	//private Integer kamId;
    private String aadhaarCardPhoto; // Base64-encoded string
    private String dlPhoto;          // Base64-encoded string
    private String panCardPhoto;     // Base64-encoded string
    private String rationCardPhoto;
    private String voteridPhoto;
	
    
    
    
	
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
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
	public String getVoteridPhoto() {
		return voteridPhoto;
	}
	public void setVoteridPhoto(String voteridPhoto) {
		this.voteridPhoto = voteridPhoto;
	}
	
    
    
    

}
