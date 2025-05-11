package com.example.PNB.APIs.dto;

import lombok.Data;

@Data
public class DynamicQRCallBackRequest {
    private String response;

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}
    
    
    
}