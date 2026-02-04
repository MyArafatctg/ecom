package com.example.ecom.services.impl;

import com.example.ecom.config.JwtConfig;
import com.example.ecom.dtos.auth.LoggingRequest;
import com.example.ecom.dtos.auth.LoggingResponse;
import com.example.ecom.repositories.UserRepository;
import com.example.ecom.services.AuthService;
import com.example.ecom.services.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager; //SecurityConfig class
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;
    private final UserRepository userRepository;

    @Override
    public LoggingResponse login(
            LoggingRequest request,
            HttpServletResponse response
    ) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        var user = userRepository.findByEmail(request.getEmail()).orElseThrow();

        LoggingResponse loggingResponse = new LoggingResponse();

        var accessToken =  jwtService.generateAccessToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);

        var cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setPath("/auth/refresh");
        cookie.setMaxAge(jwtConfig.getRefreshTokenExpiration());
        cookie.setSecure(true);

        response.addCookie(cookie);

        loggingResponse.setToken(accessToken);
        return loggingResponse;
    }

    @Override
    public LoggingResponse refreshToken(String refreshToken) {
        if(!jwtService.validateToken(refreshToken)){
            throw new AuthenticationServiceException("Invalid Refresh Token");
        }

        var userId = jwtService.getIdlFromToken(refreshToken);
        var user = userRepository.findById(userId).orElseThrow();
        var accessToken = jwtService.generateAccessToken(user);

        LoggingResponse loggingResponse = new LoggingResponse();
        loggingResponse.setToken(accessToken);

        return loggingResponse;
    }
}
