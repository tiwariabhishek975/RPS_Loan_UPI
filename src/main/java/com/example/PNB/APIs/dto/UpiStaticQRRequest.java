package com.example.PNB.APIs.dto;

import javax.validation.constraints.NotBlank;

import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class UpiStaticQRRequest {
	@NotBlank(message = "Merchant ID is required")
    private String merchantId;
    
    @NotBlank(message = "Store ID is required")
    private String storeId;
    
    @NotBlank(message = "Order ID is required")
    private String orderId;
    
    private String message;
    
    @NotBlank(message = "Amount restriction type is required")
    private String amountRestrictionType;
    
    @NotNull(message = "Active till timestamp is required")
    private long activeTill;

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getStoreId() {
		return storeId;
	}

	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAmountRestrictionType() {
		return amountRestrictionType;
	}

	public void setAmountRestrictionType(String amountRestrictionType) {
		this.amountRestrictionType = amountRestrictionType;
	}

	public long getActiveTill() {
		return activeTill;
	}

	public void setActiveTill(long activeTill) {
		this.activeTill = activeTill;
	}

    
    
	
    
}
