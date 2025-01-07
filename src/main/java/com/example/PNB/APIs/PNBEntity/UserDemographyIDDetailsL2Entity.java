package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;



import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "hl_leads")
public class UserDemographyIDDetailsL2Entity {
    
	
	
	@Id
    @Column(name = "kam_id", nullable = false)
    private Integer kamId;
    
    @Lob
    @Column(name = "aadhaar_card_photo", nullable = true)
    private byte[] aadhaarCardPhoto;

    @Lob
    @Column(name = "dl_photo", nullable = true)
    private byte[] dlPhoto;

    @Lob
    @Column(name = "pan_card_photo", nullable = true)
    private byte[] panCardPhoto;

    @Lob
    @Column(name = "ration_card_photo", nullable = true)
    private byte[] rationCardPhoto;

	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}

	public byte[] getAadhaarCardPhoto() {
		return aadhaarCardPhoto;
	}

	public void setAadhaarCardPhoto(byte[] aadhaarCardPhoto) {
		this.aadhaarCardPhoto = aadhaarCardPhoto;
	}

	public byte[] getDlPhoto() {
		return dlPhoto;
	}

	public void setDlPhoto(byte[] dlPhoto) {
		this.dlPhoto = dlPhoto;
	}

	public byte[] getPanCardPhoto() {
		return panCardPhoto;
	}

	public void setPanCardPhoto(byte[] panCardPhoto) {
		this.panCardPhoto = panCardPhoto;
	}

	public byte[] getRationCardPhoto() {
		return rationCardPhoto;
	}

	public void setRationCardPhoto(byte[] rationCardPhoto) {
		this.rationCardPhoto = rationCardPhoto;
	}


    
	
	

}
