package com.ecommerce.cart_service.mapper.impl;

import com.ecommerce.cart_service.dto.request.CartItemsRequestDTO;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.entity.CartItem;
import com.ecommerce.cart_service.exception.ResourceNotFoundException;
import com.ecommerce.cart_service.mapper.api.CartItemMapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Optional;

@Component
@Qualifier("CartItemMapper")
public class CartItemMapperImpl implements CartItemMapper {

    private final ModelMapper modelMapper;

    public CartItemMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CartItem dtoToEntity(CartItemsRequestDTO cartItemsRequestDTO) {
        CartItem cartItem = modelMapper.map(cartItemsRequestDTO, CartItem.class);
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        cartItem.setAddedAt(timestamp);

        return cartItem;
    }



    public CartItemsRequestDTO entityToDto(CartItem cartItem){
        return modelMapper.map(cartItem, CartItemsRequestDTO.class);
    }
    public CartItemsResponseDTO entityToResponseDto(CartItem cartItem){
        return modelMapper.map(cartItem, CartItemsResponseDTO.class);
    }

}
