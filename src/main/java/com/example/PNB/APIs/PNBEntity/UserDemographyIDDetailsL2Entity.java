package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;




import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "hl_leads")
public class UserDemographyIDDetailsL2Entity {
    
	
	
	@Id
	
   // @Column(name = "kam_id", nullable = false)
   // private Integer kamId;
	
	 @Column(name = "mobile_number", unique = true)
    private String mobileNumber;
    
	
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