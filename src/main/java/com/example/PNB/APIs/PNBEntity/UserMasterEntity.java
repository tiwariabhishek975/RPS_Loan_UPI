package com.example.PNB.APIs.PNBEntity;

import javax.persistence.*;

import com.example.PNB.APIs.PNBEntity.Role;

import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "user_master")
public class UserMasterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userid;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "cert_link")
    private String certLink;

    @Column(name = "rupenet_code")
    private String rupenetCode;

    @Column(name = "state")
    private String state;

    @Column(name = "user_type", nullable = false)
    private int userType;

    @Column(name = "asm_id")
    private String asmId;

    @Column(name = "cert_date")
    private LocalDate certDate;

    @Column(name = "downloaded_today")
    private boolean downloadedToday;
    
    //new entities
    
    @ManyToOne
    @JoinColumn(name = "role_id")  // Correct foreign key mapping
    private Role role;
    
    @Column(name = "created_at")  // Added column mapping
    private LocalDateTime createdAt;
    
    //@Column(name = "zone_id", nullable = false)  // Correct column name
    //private Integer zoneId;
    @Column(name = "zone_id", nullable = false)
    private Integer zoneCode;  // Changed field name to reflect zone_code reference
     //new entities end

    // Getters and setters
    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public String getCertLink() {
        return certLink;
    }

    public void setCertLink(String certLink) {
        this.certLink = certLink;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRupenetCode() {
        return rupenetCode;
    }

    public void setRupenetCode(String rupenetCode) {
        this.rupenetCode = rupenetCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getUserType() {
        return userType;
    }

    public void setUserType(int userType) {
        this.userType = userType;
    }

    public String getAsmId() {
        return asmId;
    }

    public void setAsmId(String asmId) {
        this.asmId = asmId;
    }

    public LocalDate getCertDate() {
        return certDate;
    }

    public void setCertDate(LocalDate certDate) {
        this.certDate = certDate;
    }

    public boolean isDownloadedToday() {
        return downloadedToday;
    }

    public void setDownloadedToday(boolean downloadedToday) {
        this.downloadedToday = downloadedToday;
    }

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Integer getZoneCode() {
		return zoneCode;
	}

	public void setZoneCode(Integer zoneCode) {
		this.zoneCode = zoneCode;
	}
	

	//public Integer getZoneId() {
		//return zoneId;
	//}

	//public void setZoneId(Integer zoneId) {
		//this.zoneId = zoneId;
	//}
    
    
}
