package com.example.ecom.controllers;

import com.example.ecom.dtos.servicesResponse.ApiResponse;
import com.example.ecom.dtos.user.ChangePasswordRequest;
import com.example.ecom.dtos.user.UserDto;
import com.example.ecom.dtos.user.UserRequest;
import com.example.ecom.dtos.user.UserUpdatedRequest;
import com.example.ecom.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@AllArgsConstructor

public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        var user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(
            @Valid @RequestBody UserRequest request
    ) {
        return new ResponseEntity<>(userService.createUser(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(
            @RequestBody UserUpdatedRequest request,
            @PathVariable("id") Long id)
    {
        var user = userService.updateUser(request,id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        var response = userService.deleteUser(id);
        if (!response){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/change-password")
    public ResponseEntity<?> changePassword(
            @PathVariable("id") Long id,
            @Valid @RequestBody ChangePasswordRequest request
    ){
            userService.changePassword(request, id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Password changed successfully");

            ApiResponse<Map<String, Object>> apiResponse = new ApiResponse<>();
            apiResponse.setData(response);
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return ResponseEntity.ok(apiResponse);
    }
}
