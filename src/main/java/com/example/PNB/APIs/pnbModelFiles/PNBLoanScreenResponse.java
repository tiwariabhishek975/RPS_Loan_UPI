package com.example.PNB.APIs.pnbModelFiles;

public class PNBLoanScreenResponse {
	
	

    private String message;
    private boolean success;

    // Constructor
    public PNBLoanScreenResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    // Default constructor (needed for frameworks like Spring)
    public PNBLoanScreenResponse() {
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
