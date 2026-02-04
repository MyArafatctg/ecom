package com.example.ecom.dtos.user;

import lombok.Data;

@Data
public class UserUpdatedRequest {
    private String username;
    private String email;
}
