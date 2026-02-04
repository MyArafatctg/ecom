package com.example.ecom.controllers;

import com.example.ecom.dtos.auth.LoggingRequest;
import com.example.ecom.dtos.auth.LoggingResponse;
import com.example.ecom.services.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoggingRequest request,
            HttpServletResponse response
    ) {
        return ResponseEntity.ok(authService.login(request, response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoggingResponse> refreshToken(
            @CookieValue(value = "refreshToken") String refreshToken
    ){
        if(refreshToken == null){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(authService.refreshToken(refreshToken));
    }
}
