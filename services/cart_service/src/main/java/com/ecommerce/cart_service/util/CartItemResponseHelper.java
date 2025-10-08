package com.ecommerce.cart_service.util;
import com.ecommerce.cart_service.dto.response.CartItemsResponseDTO;
import com.ecommerce.cart_service.entity.CartItem;
import com.ecommerce.cart_service.mapper.api.CartItemMapper;
import com.ecommerce.cart_service.service.impl.S3Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class CartItemResponseHelper {

    private static final Duration PRESIGNED_URL_GET_DURATION = Duration.ofMinutes(400);
    private static final Duration PRESIGNED_URL_PUT_DURATION = Duration.ofMinutes(30);

    private final CartItemMapper cartItemMapper;
    private final S3Service s3Service;

    public CartItemResponseHelper(CartItemMapper cartItemMapper, S3Service s3Service) {
        this.cartItemMapper = cartItemMapper;
        this.s3Service = s3Service;
    }

    public CartItemsResponseDTO toCartItemResponseWithPresignedUrl(CartItem cartItem, boolean isPutUrl) {
        CartItemsResponseDTO dto = cartItemMapper.entityToResponseDto(cartItem);
        if (cartItem.getImgUrl() != null && !cartItem.getImgUrl().isEmpty()) {
            String url = isPutUrl
                    ? s3Service.generatePresignedPutUrl(cartItem.getImgUrl(), PRESIGNED_URL_PUT_DURATION)
                    : s3Service.generatePresignedGetUrl(cartItem.getImgUrl(), PRESIGNED_URL_GET_DURATION);
            dto.setImgUrl(url);
        }
        return dto;
    }
}
