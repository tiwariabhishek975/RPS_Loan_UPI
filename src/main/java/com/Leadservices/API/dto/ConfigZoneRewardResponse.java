package com.Leadservices.API.dto;

public class ConfigZoneRewardResponse {
    private String message;
    private int status;
    //private Integer txnType;  // Added
    private ConfigZoneRewardRequest config;

    // Getters, Setters, Constructor
    
    
    
    public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public ConfigZoneRewardRequest getConfig() {
		return config;
	}

	public void setConfig(ConfigZoneRewardRequest config) {
		this.config = config;
	}
    
    
    public ConfigZoneRewardResponse(String message, int status, ConfigZoneRewardRequest config) {
        this.message = message;
        this.status = status;
        this.config = config;
    }

}