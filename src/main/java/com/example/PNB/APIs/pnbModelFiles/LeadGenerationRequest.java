package com.example.PNB.APIs.pnbModelFiles;



import lombok.Data;

@Data
public class LeadGenerationRequest {
	private Integer kamId;
	    private String mobileNumber;
	    private String name;
	    private String fullName;
	    private String shopName;
	    private String shopType;
	    private String revenue;
	    private String areaRevenue;
	    private String nearbyCompetitorsShops;
	    private String shopPhoto;
	    private String customerPhoto;
	    private String pinCode;
	    private Double latitude;
	    private Double longitude;
		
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
		
		
		
		
		public String getRevenue() {
			return revenue;
		}
		public void setRevenue(String revenue) {
			this.revenue = revenue;
		}
		public String getAreaRevenue() {
			return areaRevenue;
		}
		public void setAreaRevenue(String areaRevenue) {
			this.areaRevenue = areaRevenue;
		}
		public String getNearbyCompetitorsShops() {
			return nearbyCompetitorsShops;
		}
		public void setNearbyCompetitorsShops(String nearbyCompetitorsShops) {
			this.nearbyCompetitorsShops = nearbyCompetitorsShops;
		}
		public String getShopPhoto() {
			return shopPhoto;
		}
		public void setShopPhoto(String shopPhoto) {
			this.shopPhoto = shopPhoto;
		}
		public String getCustomerPhoto() {
			return customerPhoto;
		}
		public void setCustomerPhoto(String customerPhoto) {
			this.customerPhoto = customerPhoto;
		}
		public String getPinCode() {
			return pinCode;
		}
		public void setPinCode(String pinCode) {
			this.pinCode = pinCode;
		}
		public Double getLatitude() {
			return latitude;
		}
		public void setLatitude(Double latitude) {
			this.latitude = latitude;
		}
		public Double getLongitude() {
			return longitude;
		}
		public void setLongitude(Double longitude) {
			this.longitude = longitude;
		}
	    
	    
	    
    
}