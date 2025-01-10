package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "user_demography_details_L2", uniqueConstraints = @UniqueConstraint(columnNames = "mobile_number"))
public class UserDemographyIDDetailsL2Entity {
	
	
	@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //private Long id;
	@Column(name = "kam_id", nullable = false)
    private Integer kamId;
	
    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(name = "level", nullable = false)
    private String level;

    @Lob
    @Column(name = "aadhaar_card_photo", nullable = true)
    private String aadhaarCardPhoto;

    @Lob
    @Column(name = "pan_card_photo", nullable = true)
    private String panCardPhoto;

    @Lob
    @Column(name = "dl_photo", nullable = true)
    private String dlPhoto;

    @Lob
    @Column(name = "ration_card_photo", nullable = true)
    private String rationCardPhoto;

	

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

	public String getAadhaarCardPhoto() {
		return aadhaarCardPhoto;
	}

	public void setAadhaarCardPhoto(String aadhaarCardPhoto) {
		this.aadhaarCardPhoto = aadhaarCardPhoto;
	}

	public String getPanCardPhoto() {
		return panCardPhoto;
	}

	public void setPanCardPhoto(String panCardPhoto) {
		this.panCardPhoto = panCardPhoto;
	}

	public String getDlPhoto() {
		return dlPhoto;
	}

	public void setDlPhoto(String dlPhoto) {
		this.dlPhoto = dlPhoto;
	}

	public String getRationCardPhoto() {
		return rationCardPhoto;
	}

	public void setRationCardPhoto(String rationCardPhoto) {
		this.rationCardPhoto = rationCardPhoto;
	}

	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}

    
    
	
	

}
