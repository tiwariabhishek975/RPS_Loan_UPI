package com.example.PNB.APIs.dto;

import javax.validation.constraints.NotNull;

public class ZoneRewardRequest {
    @NotNull(message = "Zone ID is required")
    private Integer zoneId;

    @NotNull(message = "Hierarchy ID is required")
    private Integer hierarchyId;

    @NotNull(message = "Transaction type is required")
    private Integer txnType;
    
    @NotNull(message = "Transaction Range ID is required")
    private Long txnRangeId;

    @NotNull(message = "Product ID is required")
    private Long productId;

    // Getters and Setters
    public Integer getZoneId() { return zoneId; }
    public void setZoneId(Integer zoneId) { this.zoneId = zoneId; }
    public Integer getHierarchyId() { return hierarchyId; }
    public void setHierarchyId(Integer hierarchyId) { this.hierarchyId = hierarchyId; }
    public Integer getTxnType() { return txnType; }
    public void setTxnType(Integer txnType) { this.txnType = txnType; }
    public Long getProductId() { return productId; }
    public Long getTxnRangeId() { return txnRangeId; }
    public void setTxnRangeId(Long txnRangeId) { this.txnRangeId = txnRangeId; }
    public void setProductId(Long productId) { this.productId = productId; }
}