package com.ecommerce.cart_service.dto.response;

import com.ecommerce.cart_service.entity.Cart;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemsResponseDTO {

    private UUID itemId;
    private Cart cart;
    private UUID productId;
    private String productName;
    private String productDescription;
    private String imgUrl;
    private int quantity;
    private Float price;
    private Timestamp addedAt;

}

