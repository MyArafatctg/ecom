package com.example.ecom.dtos.user;

import com.example.ecom.validations.lowercase.Lowercase;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class UserRequest {

    @NotNull(message = "username must have some value")
    private String username;

    @Lowercase
    @NotNull
    private String email;

    @NotNull
    private String password;
}
