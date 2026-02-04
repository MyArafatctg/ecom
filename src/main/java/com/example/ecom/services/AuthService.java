package com.example.ecom.services;

import com.example.ecom.dtos.auth.LoggingRequest;
import com.example.ecom.dtos.auth.LoggingResponse;
import jakarta.servlet.http.HttpServletResponse;

public interface AuthService {
    LoggingResponse login(LoggingRequest request, HttpServletResponse response);
    LoggingResponse refreshToken(String refreshToken);
}
