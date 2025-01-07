package com.example.PNB.APIs.pnbModelFiles;

public class UserDemographyIDDetailsL2Request {

	
	
	private Integer kamId;
    private String aadhaarCardPhoto; // Base64-encoded string
    private String dlPhoto;          // Base64-encoded string
    private String panCardPhoto;     // Base64-encoded string
    private String rationCardPhoto;
	public Integer getKamId() {
		return kamId;
		
	}
	public void setKamId(Integer kamId) {
		this.kamId = kamId;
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
    
    
    
    

}
