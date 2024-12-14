package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Data
@Table(name = "lead_generation")
public class LeadGenerationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    @Column(nullable = false)
    private String name;

    private String fullName;

    @Column(name = "shop_name", nullable = false)
    private String shopName;

    @Column(name = "shop_type", nullable = false)
    private String shopType;

    private Double revenue;
    private Double areaRevenue;

    @Column(name = "nearby_competitors_shops")
    private String nearbyCompetitorsShops;

    @Column(name = "shop_photo", nullable = false, columnDefinition = "TEXT")
    private String shopPhoto; // Base64-encoded shop photo


    @Column(name = "customer_photo", columnDefinition = "TEXT")
    private String customerPhoto; // Base64-encoded customer photo (optional)

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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
    
    
    
}
