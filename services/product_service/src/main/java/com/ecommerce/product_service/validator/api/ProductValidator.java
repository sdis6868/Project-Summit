package com.ecommerce.product_service.validator.api;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;

import java.util.UUID;

public interface ProductValidator extends BaseValidator<ProductRequestDTO, UUID> {

}
