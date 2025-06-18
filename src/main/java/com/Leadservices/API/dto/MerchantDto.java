package com.Leadservices.API.dto;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class MerchantDto {
    @NotBlank private String name;
    @NotBlank private String contactNumber;
    @NotBlank @Email private String email;
    @NotBlank private String businessType;
    @NotBlank private String address;
    @NotBlank @Size(min = 8) private String password;
}