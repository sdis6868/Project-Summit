package com.ecommerce.search_service.service.api;
import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.dto.response.ProductResponseDTO;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface ProductService extends BaseService<ProductRequestDTO, UUID, ProductResponseDTO> {

    Page<ProductResponseDTO> search(String query,
                                    String categoryId,
                                    String supplierId,
                                    int page,
                                    int size);

}
