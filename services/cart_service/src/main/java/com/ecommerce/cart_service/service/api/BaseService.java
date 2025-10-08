package com.ecommerce.cart_service.service.api;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.dto.response.CartResponseDTO;

import java.util.List;


public interface BaseService <T,S>{

    public CartItemsResponseDTO addItemToCart(T item, S userId);
    public Boolean  removeItemFromCart(S itemId,S userId);
    public CartItemsResponseDTO  updateItemInCart(int quantity,S userId,  S itemId);
    public List<CartItemsResponseDTO> getItemsFromCart(S userId);
    public CartItemsResponseDTO  getItemDetails(S userId, S itemId);

}
