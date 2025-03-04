package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "txn_range")
public class TxnRange {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long txnRangeId;
	
    @Column(name = "min_amt", nullable = false)
    private Double minAmt;

    @Column(name = "max_amt", nullable = false)
    private Double maxAmt;

    @Column(name = "reward_amt", nullable = false)
    private Double rewardAmt;

    @Column(name = "txn_count", nullable = false)
    private Integer txnCount;
    
	public Integer getTxnCount() {
		return txnCount;
	}

	public void setTxnCount(Integer txnCount) {
		this.txnCount = txnCount;
	}

	public Long getTxnRangeId() {
		return txnRangeId;
	}

	public void setTxnRangeId(Long txnRangeId) {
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

    // Removed product and txnType fields

    // Getters and Setters
    
}