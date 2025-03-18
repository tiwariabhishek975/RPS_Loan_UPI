package com.example.PNB.APIs.dto;

public class TxnRangeResponse {
    private Integer id;  // New primary key
    //private Integer txnRangeId;  // Non-unique field
    private Double minAmt;
    private Double maxAmt;
    private Double rewardAmt;
    private Integer txnCount;
    private Long productId;
    private Integer zoneId;
    private Integer hierarchyId;

    // Getters/Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    //public Integer getTxnRangeId() { return txnRangeId; }
    //public void setTxnRangeId(Integer txnRangeId) { this.txnRangeId = txnRangeId; }
    public Double getMinAmt() { return minAmt; }
    public void setMinAmt(Double minAmt) { this.minAmt = minAmt; }
    public Double getMaxAmt() { return maxAmt; }
    public void setMaxAmt(Double maxAmt) { this.maxAmt = maxAmt; }
    public Double getRewardAmt() { return rewardAmt; }
    public void setRewardAmt(Double rewardAmt) { this.rewardAmt = rewardAmt; }
    public Integer getTxnCount() { return txnCount; }
    public void setTxnCount(Integer txnCount) { this.txnCount = txnCount; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getZoneId() { return zoneId; }
    public void setZoneId(Integer zoneId) { this.zoneId = zoneId; }
    public Integer getHierarchyId() { return hierarchyId; }
    public void setHierarchyId(Integer hierarchyId) { this.hierarchyId = hierarchyId; }
}