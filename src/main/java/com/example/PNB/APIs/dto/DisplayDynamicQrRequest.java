package com.example.PNB.APIs.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import lombok.Data;

@Data
public class DisplayDynamicQrRequest {
	@NotNull(message = "User ID is required") // ✅ Correct annotation for Integer
    @Min(value = 1, message = "User ID must be positive")
    private Integer userId;

    @NotBlank(message = "Mobile number is required") // This is fine (String)
    @Pattern(regexp = "^[0-9]{10}$", message = "Invalid mobile number format")
    private String mobilenumber;
    
    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be positive")
    private Long amount;

    // Optional invoiceNo
    private String invoiceNumber;
    
    

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(String mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
    
    
}
