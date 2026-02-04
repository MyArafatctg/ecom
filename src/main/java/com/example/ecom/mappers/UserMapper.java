package com.example.ecom.mappers;

import com.example.ecom.dtos.user.UserDto;
import com.example.ecom.dtos.user.UserRequest;
import com.example.ecom.dtos.user.UserUpdatedRequest;
import com.example.ecom.entites.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto ToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public User toUser(UserRequest request) {
        var user = new User();

        user.setName(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        return  user;
    }
}
