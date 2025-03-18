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
    @Column(name = "id")
    private Integer id; // Changed from Long to Integer

    @Column(name = "txn_range_id")
    private Integer txnRangeId;
    
    @Column(name = "min_amt", nullable = false)
    private Double minAmt;

    @Column(name = "max_amt", nullable = false)
    private Double maxAmt;

    @Column(name = "reward_amt", nullable = false)
    private Double rewardAmt;
    
    @Column(name = "txn_count")
    private Integer txnCount;

    // Getters/Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getTxnRangeId() { return txnRangeId; }
    public void setTxnRangeId(Integer txnRangeId) { this.txnRangeId = txnRangeId; }
    public Double getMinAmt() { return minAmt; }
    public void setMinAmt(Double minAmt) { this.minAmt = minAmt; }
    public Double getMaxAmt() { return maxAmt; }
    public void setMaxAmt(Double maxAmt) { this.maxAmt = maxAmt; }
    public Double getRewardAmt() { return rewardAmt; }
    public void setRewardAmt(Double rewardAmt) { this.rewardAmt = rewardAmt; }
    public Integer getTxnCount() { return txnCount; }
    public void setTxnCount(Integer txnCount) { this.txnCount = txnCount; }
}