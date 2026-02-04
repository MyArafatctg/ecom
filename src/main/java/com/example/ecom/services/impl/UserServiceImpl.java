package com.example.ecom.services.impl;

import com.example.ecom.dtos.user.ChangePasswordRequest;
import com.example.ecom.dtos.user.UserDto;
import com.example.ecom.dtos.user.UserRequest;
import com.example.ecom.dtos.user.UserUpdatedRequest;
import com.example.ecom.mappers.UserMapper;
import com.example.ecom.repositories.UserRepository;
import com.example.ecom.services.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::ToDto)
                .toList();
    }

    @Override
    public UserDto getUserById(Long id) {
        var user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return null;
        }
        return userMapper.ToDto(user);
    }

    @Override
    public UserDto createUser(UserRequest request) {
        var isUserExist = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (isUserExist != null) {
            throw new EntityNotFoundException("User already exists");
        };

        var user = userMapper.toUser(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return userMapper.ToDto(user);
    }

    @Override
    public UserDto updateUser(UserUpdatedRequest request, Long id) {
        var user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return null;
        }
        user.setName(request.getUsername());
        user.setEmail(request.getEmail());
        userRepository.save(user);

        return userMapper.ToDto(user);
    }

    @Override
    public boolean deleteUser(Long id) {
        var user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return false;
        }
        userRepository.delete(user);
        return true;
    }

    @Override
    public void changePassword(ChangePasswordRequest request, Long id) {
       var user = userRepository.findById(id).orElse(null);
       if (user == null) {
           throw new EntityNotFoundException("User not found");
       }

       var password = user.getPassword();

       if (!password.equals(request.getCurrentPassword())) {
           throw new EntityNotFoundException("Current password is incorrect");
       }

       if (password.equals(request.getNewPassword())) {
           throw new EntityNotFoundException("New password must be different");
       }

        user.setPassword(request.getNewPassword());
        userRepository.save(user);
    }
}
