package com.ecommerce.product_service.service.api;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.dto.response.CategoryResponseDTO;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface CategoryService extends BaseService<CategoryRequestDTO, UUID, CategoryResponseDTO> {

    Page<CategoryResponseDTO> findAll(int page, int size, UUID stewardId);
}
