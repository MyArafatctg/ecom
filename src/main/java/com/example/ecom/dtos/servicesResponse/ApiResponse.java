package com.example.ecom.dtos.servicesResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
public class ApiResponse<T> {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    private Integer statusCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    List<ErrorDto> errors;
}