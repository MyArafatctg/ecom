package com.example.ecom.services;

import com.example.ecom.dtos.carts.AddProductToCartRequest;
import com.example.ecom.dtos.carts.CartDto;
import com.example.ecom.dtos.carts.CartItemDto;
import com.example.ecom.entites.CartItem;

import java.util.UUID;

public interface CartService {
    CartDto createCart();
    CartItemDto createCartItem(AddProductToCartRequest request, UUID cartId);
    CartDto getCart(UUID cartId);
}
