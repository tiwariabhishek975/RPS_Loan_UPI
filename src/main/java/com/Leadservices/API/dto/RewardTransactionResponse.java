package com.Leadservices.API.dto;

import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RewardTransactionResponse {
    @JsonProperty("rewardstatus")
    private Boolean rewardStatus;
    private String description;
    
    // Fields excluded from serialization when null
    private Double totalRewardAmount;
    private Map<String, Double> distribution;
    private Long rewardTxnId;
    private String transactionId; // Change from Long to String
	//private Long transactionId;

    public RewardTransactionResponse() {}

    // Full constructor for success case
    public RewardTransactionResponse(Boolean rewardStatus, Double totalRewardAmount, 
                                    Map<String, Double> distribution, Long rewardTxnId, 
                                    String transactionId) {
        this.rewardStatus = rewardStatus;
        this.totalRewardAmount = totalRewardAmount;
        this.distribution = distribution;
        this.rewardTxnId = rewardTxnId;
        this.transactionId = transactionId;
    }

    // Constructor for error case
    public RewardTransactionResponse(Boolean rewardStatus, String description) {
        this.rewardStatus = rewardStatus;
        this.description = description;
    }

    // Getters and Setters
    public Boolean getRewardStatus() {
        return rewardStatus;
    }

    public void setRewardStatus(Boolean rewardStatus) {
        this.rewardStatus = rewardStatus;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getTotalRewardAmount() {
        return totalRewardAmount;
    }

    public void setTotalRewardAmount(Double totalRewardAmount) {
        this.totalRewardAmount = totalRewardAmount;
    }

    public Map<String, Double> getDistribution() {
        return distribution;
    }

    public void setDistribution(Map<String, Double> distribution) {
        this.distribution = distribution;
    }

    public Long getRewardTxnId() {
        return rewardTxnId;
    }

    public void setRewardTxnId(Long rewardTxnId) {
        this.rewardTxnId = rewardTxnId;
    }

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	

    
}