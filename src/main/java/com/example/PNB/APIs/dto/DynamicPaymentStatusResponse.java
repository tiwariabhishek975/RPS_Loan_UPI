package com.example.PNB.APIs.dto;

import javax.validation.constraints.NotNull;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DynamicPaymentStatusResponse {
	@NotNull(message = "Transaction ID must not be null")
	private String tranxId;

	@NotNull(message = "Merchant ID must not be null")
	private String merchantId;

	@NotNull(message = "Amount must not be null")
	@Positive(message = "Amount must be greater than 0")
	private Long amount;

	private String paymentStatus;
	private String paymentResponseCode;
	private String paymentMode;
	private String utr;
	private String providerReferenceId;
	private String message;

    
    
    
	
	public DynamicPaymentStatusResponse(String tranxId, String merchantId, Long amount, String paymentStatus,
			String paymentResponseCode, String paymentMode, String utr, String providerReferenceId, String message) {
		super();
		this.tranxId = tranxId;
		this.merchantId = merchantId;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
		this.paymentResponseCode = paymentResponseCode;
		this.paymentMode = paymentMode;
		this.utr = utr;
		this.providerReferenceId = providerReferenceId;
		this.message = message;
	}
	public String getTranxId() {
		return tranxId;
	}
	public void setTranxId(String tranxId) {
		this.tranxId = tranxId;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public Long getAmount() {
		return amount;
	}
	public void setAmount(Long amount) {
		this.amount = amount;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public String getPaymentResponseCode() {
		return paymentResponseCode;
	}
	public void setPaymentResponseCode(String paymentResponseCode) {
		this.paymentResponseCode = paymentResponseCode;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getUtr() {
		return utr;
	}
	public void setUtr(String utr) {
		this.utr = utr;
	}
	public String getProviderReferenceId() {
		return providerReferenceId;
	}
	public void setProviderReferenceId(String providerReferenceId) {
		this.providerReferenceId = providerReferenceId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
    
    
    
}