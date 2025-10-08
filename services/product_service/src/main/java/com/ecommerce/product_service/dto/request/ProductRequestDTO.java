package com.ecommerce.product_service.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequestDTO {

    private UUID productId;

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name must be at most 150 characters")
    private String productName;

    @NotBlank(message = "Product description is required")
    @Size(max = 1000, message = "Product description must be at most 1000 characters")
    private String productDescription;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;

    @DecimalMin(value = "0.0", message = "Discount cannot be negative")
    @DecimalMax(value = "100.0", message = "Discount cannot exceed 100%")
    private Double discount;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity cannot be negative")
    private Integer stockQuantity;

    @NotNull(message = "Category ID is required")
    private UUID categoryId;

    @NotNull(message = "SupplierId is required")
    private UUID supplierId;
    private UUID stewardId;

    private String imgUrl;

    @Size(max = 500, message = "Steward reason must be at most 500 characters")
    private String stewardReason;
}


