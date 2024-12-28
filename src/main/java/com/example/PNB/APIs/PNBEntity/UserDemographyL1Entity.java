package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "user_demography_details", uniqueConstraints = @UniqueConstraint(columnNames = "mobile_number"))
public class UserDemographyL1Entity {

	
	
	@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "kam_id", nullable = false)
    private Integer kamId;
    
	

    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(name = "level", nullable = false)
    private String level;
    private String firstname;
    private String lastname;
    private String dob;
    private String gender;
    private String fathername;
    private String mothername;
    private String currAdd;
    private String currcity;
    private String currstate;
    private String currpincode;
    private String perAdd;
    private String percity;
    private String perstate;
    private String perpincode;
    private String aadharnum;
    private String pannumber;
    private String dlnumber;
    private String voteridnum;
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
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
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
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getFathername() {
		return fathername;
	}
	public void setFathername(String fathername) {
		this.fathername = fathername;
	}
	public String getMothername() {
		return mothername;
	}
	public void setMothername(String mothername) {
		this.mothername = mothername;
	}
	public String getCurrAdd() {
		return currAdd;
	}
	public void setCurrAdd(String currAdd) {
		this.currAdd = currAdd;
	}
	public String getCurrcity() {
		return currcity;
	}
	public void setCurrcity(String currcity) {
		this.currcity = currcity;
	}
	public String getCurrstate() {
		return currstate;
	}
	public void setCurrstate(String currstate) {
		this.currstate = currstate;
	}
	public String getCurrpincode() {
		return currpincode;
	}
	public void setCurrpincode(String currpincode) {
		this.currpincode = currpincode;
	}
	public String getPerAdd() {
		return perAdd;
	}
	public void setPerAdd(String perAdd) {
		this.perAdd = perAdd;
	}
	public String getPercity() {
		return percity;
	}
	public void setPercity(String percity) {
		this.percity = percity;
	}
	public String getPerstate() {
		return perstate;
	}
	public void setPerstate(String perstate) {
		this.perstate = perstate;
	}
	public String getPerpincode() {
		return perpincode;
	}
	public void setPerpincode(String perpincode) {
		this.perpincode = perpincode;
	}
	public String getAadharnum() {
		return aadharnum;
	}
	public void setAadharnum(String aadharnum) {
		this.aadharnum = aadharnum;
	}
	public String getPannumber() {
		return pannumber;
	}
	public void setPannumber(String pannumber) {
		this.pannumber = pannumber;
	}
	public String getDlnumber() {
		return dlnumber;
	}
	public void setDlnumber(String dlnumber) {
		this.dlnumber = dlnumber;
	}
	public String getVoteridnum() {
		return voteridnum;
	}
	public void setVoteridnum(String voteridnum) {
		this.voteridnum = voteridnum;
	}
    

	
}
