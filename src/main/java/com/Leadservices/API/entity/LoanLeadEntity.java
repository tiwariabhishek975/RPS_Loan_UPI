package com.Leadservices.API.entity;

import java.time.LocalDateTime;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "hl_leads")
public class LoanLeadEntity {


	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "kam_id", nullable = false)
    private Integer kamId;

	 @Column(name = "mobile_number", nullable = false)
	 private String mobileNumber;

	 @Column(name = "user_firstname", nullable = false)
	    private String firstname;

	    @Column(name = "user_lastname", nullable = false)
	    private String lastname;

	    @Column(name = "user_dob")
	    private String dob;


    
    @Column(name = "user_currcity")
    private String userCurrentCity;

    @Column(name = "user_currstate")
    private String userCurrentState;
    
    @Column(name = "user_currpincode")
    private String usercurrpincode;
    
    @Column(name = "loan_type")
    private String loantype;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_date")
    private LocalDateTime createDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_date")
    private LocalDateTime updateDate;











	
	public String getUsercurrpincode() {
		return usercurrpincode;
	}

	public void setUsercurrpincode(String usercurrpincode) {
		this.usercurrpincode = usercurrpincode;
	}

	public String getLoantype() {
		return loantype;
	}

	public void setLoantype(String loantype) {
		this.loantype = loantype;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}

	

	public String getUserCurrentCity() {
		return userCurrentCity;
	}

	public void setUserCurrentCity(String userCurrentCity) {
		this.userCurrentCity = userCurrentCity;
	}

	public String getUserCurrentState() {
		return userCurrentState;
	}

	public void setUserCurrentState(String userCurrentState) {
		this.userCurrentState = userCurrentState;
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




}