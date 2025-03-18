// Updated TxnRangeEntry.java
package com.example.PNB.APIs.dto;

import javax.validation.constraints.NotNull;

public class TxnRangeEntry {
	private Long id; 
    @NotNull private Double minAmt;
    @NotNull private Double maxAmt;
    @NotNull private Double rewardAmt;
    // No 'id' or 'txnRangeId'
    
	public Double getMinAmt() {
		return minAmt;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setMinAmt(Double minAmt) {
		this.minAmt = minAmt;
	}
	public Double getMaxAmt() {
		return maxAmt;
	}
	public void setMaxAmt(Double maxAmt) {
		this.maxAmt = maxAmt;
	}
	public Double getRewardAmt() {
		return rewardAmt;
	}
	public void setRewardAmt(Double rewardAmt) {
		this.rewardAmt = rewardAmt;
	}
    
}