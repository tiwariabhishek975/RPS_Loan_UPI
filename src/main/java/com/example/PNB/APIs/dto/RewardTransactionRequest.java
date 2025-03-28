package com.example.PNB.APIs.dto;

import javax.validation.constraints.NotNull;

public class RewardTransactionRequest {
    @NotNull(message = "User ID is required")
    private Long userid;
    //private Long userid;
    @NotNull(message = "Transaction ID is required")
    private String transactionId;
    //private Long transactionId;
    //private Long transactionId;
    @NotNull(message = "Transaction amount is required")
    private Double tranAmount;
    @NotNull(message = "Product ID is required")
    private Long productId;

    public Long getUserid() {
		return userid;
	}
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public Double getTranAmount() { return tranAmount; }
    public void setTranAmount(Double tranAmount) { this.tranAmount = tranAmount; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
}