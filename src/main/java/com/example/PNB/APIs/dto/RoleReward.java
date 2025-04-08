package com.example.PNB.APIs.dto;

public class RoleReward {
    private String roleName;
    private Double rewardPercentage;

    // Getters and Setters
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    public Double getRewardPercentage() { return rewardPercentage; }
    public void setRewardPercentage(Double rewardPercentage) { this.rewardPercentage = rewardPercentage; }
}