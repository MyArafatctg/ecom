package com.example.ecom.mappers;

import com.example.ecom.dtos.carts.CartDto;
import com.example.ecom.dtos.carts.CartItemDto;
import com.example.ecom.dtos.carts.CartProduct;
import com.example.ecom.entites.Cart;
import com.example.ecom.entites.CartItem;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CartMapper {

    public CartDto toDto(Cart cart) {
        var cartDto = new CartDto();

        cartDto.setId(cart.getId());
        cartDto.setItems(
                cart.getCartItems()
                        .stream()
                        .map(this::toCartItemDto)
                        .collect(Collectors.toSet())
        );
        cartDto.setTotalPrice(cart.getTotalPrice());

        return cartDto;
    }

    public CartItemDto toCartItemDto(CartItem cartItem) {
        var cartItemDto = new CartItemDto();

        cartItemDto.setQuantity(cartItem.getQuantity());

        var cartProduct = new CartProduct();
        cartProduct.setId(cartItem.getProduct().getId());
        cartProduct.setName(cartItem.getProduct().getName());
        cartProduct.setPrice(cartItem.getProduct().getPrice());

        cartItemDto.setProduct(cartProduct);
        cartItemDto.setTotalPrice(cartItem.getTotalPrice());

        return cartItemDto;

    }
}
