package com.Leadservices.API.dto;

import lombok.Data;

@Data
public class ZoneRewardRequest {
    private Integer zoneId;
    private Integer hierarchyId;
    //private Integer txnType;
    private Long productId;
    private Integer txnRangeId;  // Changed to Integer
	public Integer getZoneId() {
		return zoneId;
	}
	public void setZoneId(Integer zoneId) {
		this.zoneId = zoneId;
	}
	public Integer getHierarchyId() {
		return hierarchyId;
	}
	public void setHierarchyId(Integer hierarchyId) {
		this.hierarchyId = hierarchyId;
	}
	//public Integer getTxnType() {
		//return txnType;
	//}
	//public void setTxnType(Integer txnType) {
		//this.txnType = txnType;
	//}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Integer getTxnRangeId() {
		return txnRangeId;
	}
	public void setTxnRangeId(Integer txnRangeId) {
		this.txnRangeId = txnRangeId;
	}
    
}