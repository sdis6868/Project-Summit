package com.ecommerce.product_service.dto.response;

import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponseDTO {

    private UUID categoryId;
    private String categoryName;
    private String categoryDescription;
    private String imgUrl;
    private UUID stewardId;
    private String createdAt;
    private String updatedAt;
}

