package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "hl_leads", uniqueConstraints = @UniqueConstraint(columnNames = "mobile_number"))
public class PNBDedupeMobileUserEntity {

	@Id
    
	
@Column(name = "mobile_number", nullable = false, unique = true)
private String mobileNumber;





public String getMobileNumber() {
	return mobileNumber;
}

public void setMobileNumber(String mobileNumber) {
	this.mobileNumber = mobileNumber;
}

}

