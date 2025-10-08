package com.ecommerce.cart_service.dto.request;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemsRequestDTO {

    private UUID itemId;

    @NotNull(message = "Product ID is required")
    private UUID productId;

    @NotBlank(message = "Product name is required")
    @Size(max = 100, message = "Product name cannot exceed 100 characters")
    private String productName;

    private UUID cartId;

    @Size(max = 500, message = "Product description cannot exceed 500 characters")
    private String productDescription;

    @Pattern(
            regexp = "^(http|https)://.*$",
            message = "Image URL must start with http or https"
    )

    @Column(length = 2000)
    private String imgUrl;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Float price;
}



