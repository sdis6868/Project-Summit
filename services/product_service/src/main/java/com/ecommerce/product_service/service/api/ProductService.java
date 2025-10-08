package com.ecommerce.product_service.service.api;
import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.util.Status;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;

import java.util.List;
import java.util.UUID;

public interface ProductService extends BaseService<ProductRequestDTO, UUID, ProductResponseDTO> {

    public ProductResponseDTO updateStatus(UUID productId,
                                           Status status,
                                           UUID stewardId,
                                           String stewardReason);
    public Page<ProductResponseDTO> getAllByCategory(UUID categoryId, int page, int size);
    public Page<ProductResponseDTO> getAllBySupplierId(UUID supplierId, int page, int size);
    public Page<ProductResponseDTO> getAllByStewardId(UUID categoryId, int page, int size);
    public Page<ProductResponseDTO> getAllByStatus(Status status, int page, int size);
}
