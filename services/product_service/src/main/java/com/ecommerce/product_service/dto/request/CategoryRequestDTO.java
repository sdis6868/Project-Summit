package com.ecommerce.product_service.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryRequestDTO {

    private UUID categoryId;

    @NotBlank(message = "Category name is required")
    @Size(max = 100, message = "Category name must be at most 100 characters")
    private String categoryName;

    @NotBlank(message = "Category description is required")
    @Size(max = 500, message = "Category description must be at most 500 characters")
    private String categoryDescription;

    private String imgUrl;

    @NotNull(message = "Steward ID is required")
    private UUID stewardId;
}

