package com.ecommerce.search_service.mapper.api;

import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.dto.response.ProductResponseDTO;
import com.ecommerce.search_service.entity.Product;

import java.util.UUID;

public interface ProductMapper extends BaseMapper<ProductRequestDTO, Product, ProductResponseDTO> {
}
