package com.ecommerce.search_service.controller;
import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.dto.response.ResponseDTO;
import com.ecommerce.search_service.dto.response.ProductResponseDTO;
import com.ecommerce.search_service.service.api.ProductService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@Slf4j
public class ProductController extends BaseController{

    private final ProductService productService;

    public ProductController(@Qualifier("ProductServiceImpl") ProductService productService) {
       this.productService = productService;
    }

    // ------------------- Queries -------------------


    @QueryMapping
    public ResponseDTO<?> searchProducts(
            @Argument String query,
            @Argument String categoryId,
            @Argument String supplierId,
            @Argument Integer page,
            @Argument Integer size
    ) {
        int pageNumber = (page != null && page > 0) ? page - 1 : 0;
        int pageSize = (size != null && size > 0) ? size : 10;

        Page<ProductResponseDTO> results = productService.search(query, categoryId, supplierId, pageNumber, pageSize);

        return paged(results);
    }



    // ------------------- Mutations -------------------
    @MutationMapping
    public ResponseDTO<ProductResponseDTO> createSearchProduct(@Valid @Argument("input") ProductRequestDTO productDTO) {
        ProductResponseDTO productResponseDTO = productService.create(productDTO);
        return ok(productResponseDTO,null);
    }

    @MutationMapping
    public ResponseDTO<ProductResponseDTO> updateSearchProduct(@Valid @Argument("input") ProductRequestDTO productDTO) {
        ProductResponseDTO productResponseDTO = productService.update(productDTO);
        return ok(productResponseDTO,null);
    }

    @MutationMapping
    public ResponseDTO<ProductResponseDTO> deleteSearchProduct(@Argument UUID productId) {
        productService.delete(productId);
        return ok(null,null);
    }


}
