package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "hl_leads", uniqueConstraints = @UniqueConstraint(columnNames = "mobile_number"))
public class UserDemographyL1Entity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
    
	@Column(name = "kam_id")
    private Integer kamId;

   
    @Column(name = "mobile_number", unique = true)
    private String mobileNumber;

    @Column(name = "user_level")
    private String level;

    @Column(name = "user_firstname")
    private String firstname;

    @Column(name = "user_lastname")
    private String lastname;

    @Column(name = "user_dob")
    private String dob;

    @Column(name = "user_gender")
    private String gender;

    @Column(name = "user_fathername")
    private String fathername;

    @Column(name = "user_mothername")
    private String mothername;

    @Column(name = "user_curuserradd")
    private String usercurrAdd;

    @Column(name = "user_currvillage")
    private String currvillage;

    @Column(name = "user_currcity")
    private String currcity;

    @Column(name = "user_currstate")
    private String currstate;

    @Column(name = "user_currpincode")
    private String usercurrpincode;

    @Column(name = "user_peradd")
    private String perAdd;

    @Column(name = "user_pervillage")
    private String perrvillage;

    @Column(name = "user_percity")
    private String percity;

    @Column(name = "user_perstate")
    private String perstate;

    @Column(name = "user_perpincode")
    private String perpincode;

    @Column(name = "user_aadharnum")
    private String aadharnum;

    @Column(name = "user_pannumber")
    private String pannumber;

    @Column(name = "user_dlnumber")
    private String dlnumber;

    @Column(name = "user_voterid_num")
    private String voteridnum;

    @Column(name = "user_officename")
    private String officeName;
    
    @Column(name = "loan_type")
    private String loantype;
    
    

	

	
	public String getLoantype() {
		return loantype;
	}

	public void setLoantype(String loantype) {
		this.loantype = loantype;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDlnumber() {
		return dlnumber;
	}

	public void setDlnumber(String dlnumber) {
		this.dlnumber = dlnumber;
	}

	

	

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

	public String getUsercurrAdd() {
		return usercurrAdd;
	}

	public void setUsercurrAdd(String usercurrAdd) {
		this.usercurrAdd = usercurrAdd;
	}

	public String getCurrvillage() {
		return currvillage;
	}

	public void setCurrvillage(String currvillage) {
		this.currvillage = currvillage;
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

	public String getUsercurrpincode() {
		return usercurrpincode;
	}

	public void setUsercurrpincode(String usercurrpincode) {
		this.usercurrpincode = usercurrpincode;
	}

	public String getPerAdd() {
		return perAdd;
	}

	public void setPerAdd(String perAdd) {
		this.perAdd = perAdd;
	}

	public String getPerrvillage() {
		return perrvillage;
	}

	public void setPerrvillage(String perrvillage) {
		this.perrvillage = perrvillage;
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

	

	public String getVoteridnum() {
		return voteridnum;
	}

	public void setVoteridnum(String voteridnum) {
		this.voteridnum = voteridnum;
	}

	public String getOfficeName() {
		return officeName;
	}

	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	

	
    
    
    
    
}