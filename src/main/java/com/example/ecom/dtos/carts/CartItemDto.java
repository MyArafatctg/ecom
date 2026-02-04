package com.example.ecom.dtos.carts;

import com.example.ecom.dtos.product.ProductDto;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemDto {
    private CartProduct product;
    private int quantity;
    private BigDecimal totalPrice  = BigDecimal.ZERO;
}
