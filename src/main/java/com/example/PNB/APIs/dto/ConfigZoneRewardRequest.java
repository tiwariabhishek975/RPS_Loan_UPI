 package com.example.PNB.APIs.dto;

import java.util.List;
import lombok.Data;

@Data
public class ConfigZoneRewardRequest {
    private Integer zoneId;
    private Integer hierarchyId;
    //private Integer txnType;
    private Long productId;
    private List<TxnRangeEntry> txnRanges;

    @Data
    public static class TxnRangeEntry {
        private Double minAmt;
        private Double maxAmt;
        private Double rewardAmt;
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

	public List<TxnRangeEntry> getTxnRanges() {
		return txnRanges;
	}

	public void setTxnRanges(List<TxnRangeEntry> txnRanges) {
		this.txnRanges = txnRanges;
	}
    
}