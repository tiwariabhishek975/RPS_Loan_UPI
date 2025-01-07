package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "mobile_users", uniqueConstraints = @UniqueConstraint(columnNames = "mobile_number"))
public class PNBDedupeMobileUserEntity {
	
	
	

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "mobile_number", nullable = false, unique = true)
private String mobileNumber;

@Column(name = "user_name", nullable = false)
private String userName;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getMobileNumber() {
	return mobileNumber;
}

public void setMobileNumber(String mobileNumber) {
	this.mobileNumber = mobileNumber;
}

public String getUserName() {
	return userName;
}

public void setUserName(String userName) {
	this.userName = userName;
}





}

