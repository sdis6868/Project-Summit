package com.ecommerce.cart_service.controller;

import com.ecommerce.cart_service.dto.request.CartItemsRequestDTO;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.dto.response.ResponseDTO;
import com.ecommerce.cart_service.service.api.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class CartController extends BaseController {

    private final CartService cartService;

    public CartController(@Qualifier("CartService") CartService cartService) {
        this.cartService = cartService;
    }

    // ------------------- Queries -------------------

    @QueryMapping
    public ResponseDTO<List<CartItemsResponseDTO>> getCartItems(@Argument UUID userId) {
        List<CartItemsResponseDTO> cartItemsResponseDTOS = cartService.getItemsFromCart(userId);
        return ok(cartItemsResponseDTOS,null);
    }

    @QueryMapping
    public ResponseDTO<CartItemsResponseDTO> getItemDetails(@Argument UUID userId,@Argument UUID itemId) {
        CartItemsResponseDTO cartItemsResponseDTO = cartService.getItemDetails(userId,itemId);
        return ok(cartItemsResponseDTO, null);
    }

    // ------------------- Mutations -------------------

    @MutationMapping
    public ResponseDTO<CartItemsResponseDTO> addProduct(@Valid @Argument("input") CartItemsRequestDTO requestDTO, @Argument UUID userId) {
        CartItemsResponseDTO cartItemsResponseDTO = cartService.addItemToCart(requestDTO,userId);
        return created(cartItemsResponseDTO);
    }

    @MutationMapping
    public ResponseDTO<CartItemsResponseDTO> updateCartProduct(@Argument int quantity, @Argument UUID userId, @Argument UUID itemId) {
        CartItemsResponseDTO cartItemsResponseDTO = cartService.updateItemInCart(quantity,userId,itemId);
        return ok(cartItemsResponseDTO, null);
    }

    @MutationMapping
    public ResponseDTO<Boolean> removeProduct( @Argument UUID userId, @Argument UUID itemId) {
        Boolean cartItemsResponseDTO = cartService.removeItemFromCart(itemId, userId);
        return ok(cartItemsResponseDTO, null);
    }
}
