package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "coapplicant_details_l4", uniqueConstraints = {@UniqueConstraint(columnNames = "mobile_number")})
public class CoapplicantDetailsL4Entity {

	
	
	@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
   // private Long id;
	@Column(name = "kam_id", nullable = false)
    private Integer kamId;
	
    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "relation_with_applicant")
    private String relationWithApplicant;

    @Column(name = "occupation")
    private String occupation;

    @Column(name = "income")
    private Double income;

    @Column(name = "address")
    private String address;

    
    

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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

    
    
    
}
