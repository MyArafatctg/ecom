package com.example.ecom.exceptions;

import com.example.ecom.dtos.servicesResponse.ApiResponse;
import com.example.ecom.dtos.servicesResponse.ErrorDto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ApplicationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleException(MethodArgumentNotValidException exception) {
        ApiResponse<?> serviceResponse = new ApiResponse<>();
        List<ErrorDto> errors = new ArrayList<>();
        exception.getBindingResult().getAllErrors().forEach(
                error -> {
                    ErrorDto errorDto = new ErrorDto();
                    errorDto.setMessage(error.getDefaultMessage());
                    errors.add(errorDto);
                }
        );
        serviceResponse.setErrors(errors);
        serviceResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(serviceResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleException(EntityNotFoundException e) {
        ApiResponse<?> apiResponse = new ApiResponse<>();
        List<ErrorDto> errors = new ArrayList<>();

        ErrorDto errorDto = new ErrorDto();
        errorDto.setMessage(e.getMessage());
        errors.add(errorDto);

        apiResponse.setErrors(errors);
        apiResponse.setStatusCode(HttpStatus.NOT_FOUND.value());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleException(AccessDeniedException e) {
        ApiResponse<?> apiResponse = new ApiResponse<>();
        List<ErrorDto> errors = new ArrayList<>();

        ErrorDto errorDto = new ErrorDto();
        errorDto.setMessage(e.getMessage());
        errors.add(errorDto);

        apiResponse.setErrors(errors);
        apiResponse.setStatusCode(HttpStatus.UNAUTHORIZED.value());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiResponse);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleException(BadCredentialsException e) {
        ApiResponse<?> apiResponse = new ApiResponse<>();
        List<ErrorDto> errors = new ArrayList<>();

        ErrorDto errorDto = new ErrorDto();
        errorDto.setMessage("Username or password is incorrect");
        errors.add(errorDto);

        apiResponse.setErrors(errors);
        apiResponse.setStatusCode(HttpStatus.UNAUTHORIZED.value());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiResponse);
    }

    @ExceptionHandler(AuthenticationServiceException.class)
    public ResponseEntity<?> handleException(AuthenticationServiceException e) {
        ApiResponse<?> apiResponse = new ApiResponse<>();
        List<ErrorDto> errors = new ArrayList<>();

        ErrorDto errorDto = new ErrorDto();
        errorDto.setMessage(e.getMessage());
        errors.add(errorDto);

        apiResponse.setErrors(errors);
        apiResponse.setStatusCode(HttpStatus.UNAUTHORIZED.value());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiResponse);
    }
}
