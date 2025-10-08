package com.ecommerce.cart_service.mapper.api;

import com.ecommerce.cart_service.dto.request.CartItemsRequestDTO;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.entity.Cart;
import com.ecommerce.cart_service.entity.CartItem;

public interface CartItemMapper extends BaseMapper<CartItemsRequestDTO, CartItem, CartItemsResponseDTO> {

}
