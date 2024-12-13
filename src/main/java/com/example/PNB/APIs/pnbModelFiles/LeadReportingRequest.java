package com.example.PNB.APIs.pnbModelFiles;

import lombok.Data;

@Data
public class LeadReportingRequest {
    private String mobileNumber;
    private String name;
    private String fullName;
    private String shopName;
    private String shopType;
    private Double revenue;
    private Double areaRevenue;
    private String nearbyCompetitorsShops;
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
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public String getShopType() {
		return shopType;
	}
	public void setShopType(String shopType) {
		this.shopType = shopType;
	}
	public Double getRevenue() {
		return revenue;
	}
	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}
	public Double getAreaRevenue() {
		return areaRevenue;
	}
	public void setAreaRevenue(Double areaRevenue) {
		this.areaRevenue = areaRevenue;
	}
	public String getNearbyCompetitorsShops() {
		return nearbyCompetitorsShops;
	}
	public void setNearbyCompetitorsShops(String nearbyCompetitorsShops) {
		this.nearbyCompetitorsShops = nearbyCompetitorsShops;
	}
    
    
    
}