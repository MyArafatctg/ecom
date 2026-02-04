package com.example.ecom.dtos.carts;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartProduct {
    private Long id;
    private String name;
    private BigDecimal price =BigDecimal.ZERO;
}
