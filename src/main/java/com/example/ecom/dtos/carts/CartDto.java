package com.example.ecom.dtos.carts;


import lombok.Data;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@Data
public class CartDto {
    private UUID id;
    Set<CartItemDto> items = new LinkedHashSet<>();
    private BigDecimal totalPrice = BigDecimal.ZERO;
}
