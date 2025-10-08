package com.ecommerce.product_service.controller;
import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ResponseDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.service.api.ProductService;
import com.ecommerce.product_service.util.Status;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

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
    public ResponseDTO<?> getAllProducts(@Argument int page, @Argument int size) {
        Page<ProductResponseDTO> productResponseDTO = productService.findAll(page-1,size);
        return paged(productResponseDTO);
    }

    @QueryMapping
    public ResponseDTO<ProductResponseDTO> getProductById(@Valid @Argument UUID productId) {
        ProductResponseDTO productResponseDTO = productService.findById(productId);
        return ok(productResponseDTO,null);
    }

    @QueryMapping
    public ResponseDTO<?> getProductByCategory(@Valid @Argument UUID categoryId,@Argument int page,@Argument int size) {
        Page<ProductResponseDTO> productResponseDTO = productService.getAllByCategory(categoryId, page-1, size);
        return paged(productResponseDTO);
    }

    @QueryMapping
    public ResponseDTO<?> getProductByStatus(@Valid @Argument Status status, @Argument int page, @Argument int size) {
        Page<ProductResponseDTO> productResponseDTO = productService.getAllByStatus(status, page-1,size);
        return paged(productResponseDTO);
    }

    @QueryMapping
    public ResponseDTO<?> getProductBySupplierId(@Valid @Argument UUID supplierId, @Argument int page, @Argument int size) {
        Page<ProductResponseDTO> productResponseDTO = productService.getAllBySupplierId(supplierId, page-1, size);
        return paged(productResponseDTO);
    }


    @QueryMapping
    public ResponseDTO<?> getProductByStewardId(@Valid @Argument UUID stewardId, @Argument int page, @Argument int size) {
        Page<ProductResponseDTO> productResponseDTO = productService.getAllByStewardId(stewardId, page-1, size);
        return paged(productResponseDTO);
    }

    // ------------------- Mutations -------------------
    @MutationMapping
    public ResponseDTO<ProductResponseDTO> createProduct(@Valid @Argument("input") ProductRequestDTO productDTO) {
        ProductResponseDTO productResponseDTO = productService.create(productDTO);
        return ok(productResponseDTO,null);
    }

    @MutationMapping
    public ResponseDTO<ProductResponseDTO> updateProduct(@Valid @Argument("input") ProductRequestDTO productDTO) {
        ProductResponseDTO productResponseDTO = productService.update(productDTO);
        return ok(productResponseDTO,null);
    }

    @MutationMapping
    public ResponseDTO<ProductResponseDTO> updateProductStatus(@Valid @Argument UUID productId,
                                                               @Argument Status status,
                                                               @Argument UUID stewardId,
                                                               @Argument String stewardReason) {
        ProductResponseDTO productResponseDTO = productService.updateStatus(productId, status,stewardId,stewardReason);
        return ok(productResponseDTO,null);
    }

    @MutationMapping
    public ResponseDTO<ProductResponseDTO> deleteProduct(@Argument UUID productId) {
        productService.delete(productId);
        return ok(null,null);
    }


}
