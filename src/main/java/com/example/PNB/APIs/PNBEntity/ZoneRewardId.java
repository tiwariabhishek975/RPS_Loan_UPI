package com.example.PNB.APIs.PNBEntity;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Embeddable;

@Embeddable // Required annotation for composite keys
public class ZoneRewardId implements Serializable {
	
    private Integer zoneId;
    private Integer hierarchyId;
    private Integer txnType;
    private Long productId; // Add productId to the composite key
    // Default constructor (required for JPA)
    public ZoneRewardId() {}

    // Parameterized constructor (optional)
    public ZoneRewardId(Integer zoneId, Integer hierarchyId, 
            Integer txnType, Long productId) {
this.zoneId = zoneId;
this.hierarchyId = hierarchyId;
this.txnType = txnType;
this.productId = productId;
}

    // Getters and Setters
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

    public Integer getTxnType() {
        return txnType;
    }

    public void setTxnType(Integer txnType) {
        this.txnType = txnType;
    }
    

    public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	// Required: equals() and hashCode()
	// Update equals() and hashCode()
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof ZoneRewardId)) return false;
	    ZoneRewardId that = (ZoneRewardId) o;
	    return Objects.equals(zoneId, that.zoneId) &&
	           Objects.equals(hierarchyId, that.hierarchyId) &&
	           Objects.equals(txnType, that.txnType) &&
	           Objects.equals(productId, that.productId);
	}

	@Override
	public int hashCode() {
	    return Objects.hash(zoneId, hierarchyId, txnType, productId);
	}
}