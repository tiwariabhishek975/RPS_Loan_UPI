package com.example.PNB.APIs.dto;

public class GetTxnRangeResponse {
	
	
	private Integer id;
    private Integer txnRangeId;
    private Double minAmt;
    private Double maxAmt;
    private Double rewardAmt;

    // Constructor
    public GetTxnRangeResponse(Integer id, Integer txnRangeId, Double minAmt, Double maxAmt, Double rewardAmt) {
        this.id = id;
        this.txnRangeId = txnRangeId;
        this.minAmt = minAmt;
        this.maxAmt = maxAmt;
        this.rewardAmt = rewardAmt;
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getTxnRangeId() {
		return txnRangeId;
	}

	public void setTxnRangeId(Integer txnRangeId) {
		this.txnRangeId = txnRangeId;
	}

	public Double getMinAmt() {
		return minAmt;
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