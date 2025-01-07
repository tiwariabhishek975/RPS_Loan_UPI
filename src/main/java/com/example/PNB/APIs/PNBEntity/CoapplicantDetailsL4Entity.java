package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "hl_leads", uniqueConstraints = {@UniqueConstraint(columnNames = "mobile_number")})
public class CoapplicantDetailsL4Entity {

	
	
	@Id
    @Column(name = "kam_id", nullable = false)
    private Integer kamId;

    
    
    @Column(name = "coapplicant_level", nullable = false)
    private String level;

    @Column(name = "coapplicant_mobile_number", nullable = false)
    private String coApplicantMobileNumber;

    @Column(name = "coapplicant_fullname", nullable = false)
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


	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}

	

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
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


	
    
    
    
}
