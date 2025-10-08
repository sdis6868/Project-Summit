package com.ecommerce.product_service.dto.response;

import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDTO {

    private UUID productId;
    private String productName;
    private String productDescription;
    private Double price;
    private Double discount;
    private Integer stockQuantity;
    private String status;
    private String imgUrl;
    private UUID stewardId;
    private String stewardReason;
    private UUID supplierId;
    private String createdAt;
    private String updatedAt;
    private CategoryResponseDTO category;
}

