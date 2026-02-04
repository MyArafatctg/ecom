package com.example.ecom.services;

import com.example.ecom.dtos.user.ChangePasswordRequest;
import com.example.ecom.dtos.user.UserDto;
import com.example.ecom.dtos.user.UserRequest;
import com.example.ecom.dtos.user.UserUpdatedRequest;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService {
    List<UserDto> getUsers();
    UserDto getUserById(Long id);
    UserDto createUser(UserRequest request);
    UserDto updateUser(UserUpdatedRequest request, Long id);
    boolean deleteUser(Long id);

    void changePassword(ChangePasswordRequest request, Long id);

}
