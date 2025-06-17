package com.Leadservices.API.dto;

import com.Leadservices.API.entity.Employee;
import com.Leadservices.API.entity.Merchant;
import com.Leadservices.API.entity.Partner;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CollectionResponse {
    
    private Long transactionId;
    private Double tranAmount;
    private Merchant merchant;
    private Partner partner;
    private Employee employee;
    private String remarks;
    private String status;
    private String otp;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime otpExpiry;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}