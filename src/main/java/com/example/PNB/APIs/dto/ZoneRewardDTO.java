package com.example.PNB.APIs.dto;

import java.util.List;

public class ZoneRewardDTO {
    private Integer zoneId;
    private Integer hierarchyId;
    private Integer txnType;
    private Long productId;
    private Integer txnRangeId;
    private Integer zoneCode;
    private List<RoleReward> roleRewards;

    // Getters and Setters
    public Integer getZoneId() { return zoneId; }
    public void setZoneId(Integer zoneId) { this.zoneId = zoneId; }
    public Integer getHierarchyId() { return hierarchyId; }
    public void setHierarchyId(Integer hierarchyId) { this.hierarchyId = hierarchyId; }
    public Integer getTxnType() { return txnType; }
    public void setTxnType(Integer txnType) { this.txnType = txnType; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getTxnRangeId() { return txnRangeId; }
    public void setTxnRangeId(Integer txnRangeId) { this.txnRangeId = txnRangeId; }
    public Integer getZoneCode() { return zoneCode; }
    public void setZoneCode(Integer zoneCode) { this.zoneCode = zoneCode; }
    public List<RoleReward> getRoleRewards() { return roleRewards; }
    public void setRoleRewards(List<RoleReward> roleRewards) { this.roleRewards = roleRewards; }
}