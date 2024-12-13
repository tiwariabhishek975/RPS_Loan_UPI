package com.example.PNB.APIs.pnbModelFiles;

public class PNBAuthOTPResponse {

	
	
	private String message;
    private boolean success;

    
    
    public PNBAuthOTPResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }
 
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}
    
    
}
