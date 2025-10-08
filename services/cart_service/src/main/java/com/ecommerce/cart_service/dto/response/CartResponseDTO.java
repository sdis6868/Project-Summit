package com.ecommerce.cart_service.dto.response;

import com.ecommerce.cart_service.entity.CartItem;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartResponseDTO {

    private UUID cartId;
    private UUID userId;
    private Set<CartItem> items = new HashSet<>();
    private String createdAt;
    private String updatedAt;
}

