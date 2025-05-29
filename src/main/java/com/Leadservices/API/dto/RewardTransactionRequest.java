package com.Leadservices.API.dto;

import javax.validation.constraints.NotNull;

public class RewardTransactionRequest {
    @NotNull(message = "User ID is required")
    private Long userid;
    @NotNull(message = "Transaction ID is required")
    private String transactionId;
    @NotNull(message = "Transaction amount is required")
    private Double tranAmount;
    @NotNull(message = "Product ID is required")
    private Long productId;
    //@NotNull(message = "Transaction type is required")
    //private Integer txnType;

    // Getters and Setters
    public Long getUserid() { return userid; }
    public void setUserid(Long userid) { this.userid = userid; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public Double getTranAmount() { return tranAmount; }
    public void setTranAmount(Double tranAmount) { this.tranAmount = tranAmount; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    //public Integer getTxnType() { return txnType; }
    //public void setTxnType(Integer txnType) { this.txnType = txnType; }
}