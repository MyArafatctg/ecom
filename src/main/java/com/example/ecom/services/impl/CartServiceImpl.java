package com.example.ecom.services.impl;

import com.example.ecom.dtos.carts.AddProductToCartRequest;
import com.example.ecom.dtos.carts.CartDto;
import com.example.ecom.dtos.carts.CartItemDto;
import com.example.ecom.dtos.servicesResponse.ApiResponse;
import com.example.ecom.entites.Cart;
import com.example.ecom.entites.CartItem;
import com.example.ecom.mappers.CartMapper;
import com.example.ecom.repositories.CartItemRepository;
import com.example.ecom.repositories.CartRepository;
import com.example.ecom.repositories.ProductRepository;
import com.example.ecom.services.CartService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;

    private final CartMapper cartMapper;

    @Override
    public CartDto createCart() {
        var cart = new Cart();
        cartRepository.save(cart);

        return cartMapper.toDto(cart);
    }

    @Override
    public CartItemDto createCartItem(AddProductToCartRequest request, UUID cartId) {

        var cart = cartRepository.findById(cartId).orElseThrow(
                () -> new EntityNotFoundException("Cart with id: " + cartId + " not found")
        );

        var product = productRepository.findById(request.getProductId()).orElseThrow(
                () -> new EntityNotFoundException("Product with id: " + request.getProductId() + " not found")
        );

        var cartItem = cart.getCartItems()
                        .stream()
                        .filter(item -> item.getProduct().getId().equals(product.getId()))
                        .findFirst()
                        .orElse(null);

        if (cartItem != null) {
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setCart(cart);
            cartItem.setQuantity(1);

            cart.getCartItems().add(cartItem);
        }

        cartRepository.save(cart);

        return cartMapper.toCartItemDto(cartItem);
    }

    @Override
    public CartDto getCart(UUID cartId) {
        var cart = cartRepository.findById(cartId).orElseThrow(
                () -> new EntityNotFoundException("Cart with id: " + cartId + " not found")
        );

        return cartMapper.toDto(cart);
    }
}
