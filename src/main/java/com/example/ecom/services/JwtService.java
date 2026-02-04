package com.example.ecom.services;

import com.example.ecom.entites.User;

public interface JwtService {
    String generateAccessToken(User user);
    String generateRefreshToken(User user);
    boolean validateToken(String token);
    Long getIdlFromToken(String token);
}
