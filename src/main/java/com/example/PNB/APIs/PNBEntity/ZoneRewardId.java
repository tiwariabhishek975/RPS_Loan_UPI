package com.example.PNB.APIs.PNBEntity;

import java.io.Serializable;
import javax.persistence.Embeddable;

@Embeddable // Required annotation for composite keys
public class ZoneRewardId implements Serializable {
	
    private Integer zoneId;
    private Integer hierarchyId;
    private Integer txnType;

    // Default constructor (required for JPA)
    public ZoneRewardId() {}

    // Parameterized constructor (optional)
    public ZoneRewardId(Integer zoneId, Integer hierarchyId, Integer txnType) {
        this.zoneId = zoneId;
        this.hierarchyId = hierarchyId;
        this.txnType = txnType;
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

    // Required: equals() and hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ZoneRewardId)) return false;
        ZoneRewardId that = (ZoneRewardId) o;
        return zoneId.equals(that.zoneId) &&
               hierarchyId.equals(that.hierarchyId) &&
               txnType.equals(that.txnType);
    }

    @Override
    public int hashCode() {
        int result = zoneId.hashCode();
        result = 31 * result + hierarchyId.hashCode();
        result = 31 * result + txnType.hashCode();
        return result;
    }
}