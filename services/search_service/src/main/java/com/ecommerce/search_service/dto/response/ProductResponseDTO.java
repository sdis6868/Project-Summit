package com.ecommerce.search_service.dto.response;

import lombok.*;

import java.util.Date;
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
    private String imgUrl;
    private UUID supplierId;
    private UUID categoryId;
    private Date createdAt;
    private Date  updatedAt;
}

