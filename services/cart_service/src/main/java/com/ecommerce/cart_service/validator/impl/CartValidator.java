package com.ecommerce.cart_service.validator.impl;

import com.ecommerce.cart_service.dto.request.CartItemsRequestDTO;
import com.ecommerce.cart_service.entity.Cart;
import com.ecommerce.cart_service.entity.CartItem;
import com.ecommerce.cart_service.exception.ResourceNotFoundException;
import com.ecommerce.cart_service.repo.CartItemRepository;
import com.ecommerce.cart_service.validator.api.BaseValidator;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CartValidator implements BaseValidator<Cart, CartItemsRequestDTO, UUID> {

    private final CartItemRepository cartItemRepository;

    public CartValidator(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public void addItem(Cart cart, CartItemsRequestDTO requestDto){

        if (cartItemRepository.existsByProductIdAndCart_CartId(requestDto.getProductId(), cart.getCartId())) {
            throw new ResourceNotFoundException("Already exist");
        }
    }
    public void removeItem(Cart cart,UUID itemId){
        if (cart == null || !cartItemRepository.existsByItemId(itemId)){
            throw new ResourceNotFoundException("Cart or Item not found");
        }
    }
    public void updateItem(Cart cart,UUID itemId){
        if (cart == null || !cartItemRepository.existsByItemId(itemId)) {
            throw new ResourceNotFoundException("Cart or Item not found");
        }
    }
    public void getItem(Cart cart){
        if (cart == null){
            throw new ResourceNotFoundException("Cart not found");
        }
    }
    public void getItemDetails(Cart cart,UUID itemId){

        CartItem cartItem = cartItemRepository.findById(itemId).orElse(null);
        if (cartItem == null) {
            throw new ResourceNotFoundException("Item not found");
        }else {
            if (!cartItem.getCart().getCartId().equals(cart.getCartId())) {
                throw new ResourceNotFoundException("Item does not belong to the user's cart");
            }
        }
    }

}
