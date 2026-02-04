package com.example.ecom.controllers;

import com.example.ecom.dtos.carts.AddProductToCartRequest;
import com.example.ecom.dtos.carts.CartDto;
import com.example.ecom.dtos.carts.CartItemDto;
import com.example.ecom.dtos.servicesResponse.ApiResponse;
import com.example.ecom.entites.Cart;
import com.example.ecom.services.CartService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<?> createCart() {
        ApiResponse<CartDto> apiResponse = new ApiResponse<>();
        var cartDto = cartService.createCart();
        apiResponse.setData(cartDto);
        apiResponse.setStatusCode(HttpStatus.CREATED.value());

        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @PostMapping("/{cartId}")
    public ResponseEntity<?> addToCart(
            @Valid @RequestBody AddProductToCartRequest request,
            @PathVariable("cartId") UUID cartId
            )
    {
        var cartItemDto = cartService.createCartItem(request, cartId);

        ApiResponse<CartItemDto> apiResponse = new ApiResponse<>();
        apiResponse.setData(cartItemDto);
        apiResponse.setStatusCode(HttpStatus.CREATED.value());

        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<?> getCart(@PathVariable("cartId") UUID cartId) {

        var cartDto = cartService.getCart(cartId);

        ApiResponse<CartDto> apiResponse = new ApiResponse<>();
        apiResponse.setData(cartDto);
        apiResponse.setStatusCode(HttpStatus.OK.value());

        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
}
