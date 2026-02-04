package com.example.ecom.dtos.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoggingRequest {
    @NotBlank
    private String email;

    @NotBlank
    private String password;
}
