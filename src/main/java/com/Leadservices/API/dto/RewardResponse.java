package com.Leadservices.API.dto;

import java.util.Map;

public class RewardResponse {
	private Long userid;
    //private Long userid;
	private String userName;
    //private String userName;
    private Integer zoneId;
    private String role;
    private Map<String, Double> distribution;
    private Long productId; 

    public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	// Getters and Setters
   
	
	
    public Integer getZoneId() {
        return zoneId;
    }

    public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setZoneId(Integer zoneId) {
        this.zoneId = zoneId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Map<String, Double> getDistribution() {
        return distribution;
    }

    public void setDistribution(Map<String, Double> distribution) {
        this.distribution = distribution;
    }
}