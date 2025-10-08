package com.ecommerce.product_service.mapper.api;

import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.util.Status;

import java.util.UUID;

public interface ProductMapper extends BaseMapper<ProductRequestDTO, Product, ProductResponseDTO> {

    public Product dtoToEntityUpdateWithId(UUID productId, Status status, UUID stewardId, String stewardReason);
}
