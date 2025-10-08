package com.ecommerce.search_service.service.impl;
import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.dto.response.ProductResponseDTO;
import com.ecommerce.search_service.entity.Product;
import com.ecommerce.search_service.exception.InternalException;
import com.ecommerce.search_service.mapper.api.ProductMapper;
import com.ecommerce.search_service.repo.ProductRepository;
import com.ecommerce.search_service.service.api.ProductService;
import com.ecommerce.search_service.util.ProductResponseHelper;
import com.ecommerce.search_service.validator.api.ProductValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.time.Duration;
import java.util.UUID;

@Service
@Slf4j
@Qualifier("ProductServiceImpl")
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductValidator productValidator;
    private final ProductMapper productMapper;
    private final S3Service s3Service;
    private final ProductResponseHelper productResponseHelper;

    public ProductServiceImpl(ProductRepository productRepository,
                              @Qualifier("ProductMapperImpl") ProductMapper productMapper,
                              @Qualifier("ProductValidator") ProductValidator productValidator,
                              S3Service s3Service,
                              ProductResponseHelper productResponseHelper
    ) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.productValidator = productValidator;
        this.s3Service = s3Service;
        this.productResponseHelper = productResponseHelper;

    }


    public Page<ProductResponseDTO> search(String query, String categoryId, String supplierId, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);

        Page<Product> products;

        if (query != null && !query.isEmpty()) {
            products = productRepository.findByProductNameContainingOrProductDescriptionContaining(query, query, pageRequest);
        } else if (categoryId != null && supplierId != null) {
            products = productRepository.findByCategoryIdAndSupplierId(categoryId, supplierId, pageRequest);
        } else if (categoryId != null) {
            products = productRepository.findByCategoryId(categoryId, pageRequest);
        } else if (supplierId != null) {
            products = productRepository.findBySupplierId(supplierId, pageRequest);
        } else {
            products = productRepository.findAll(pageRequest);
        }

        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));

    }

    public ProductResponseDTO create(ProductRequestDTO requestDTO){

        String presignedUrl = requestDTO.getImgUrl();
        String objectKey = presignedUrl.substring(presignedUrl.lastIndexOf("/") + 1, presignedUrl.indexOf("?"));
        requestDTO.setImgUrl(objectKey);

        productValidator.postValidator(requestDTO);
        Product product = productMapper.dtoToEntity(requestDTO);

        Product productSave = productRepository.save(product);

        return productResponseHelper.toProductResponseWithPresignedUrl(productSave, false);


    }


    public ProductResponseDTO update(ProductRequestDTO requestDTO){
        productValidator.patchValidator(requestDTO);
        Product product = productMapper.dtoToEntity(requestDTO);
        Product productSave = productRepository.save(product);

        return productResponseHelper.toProductResponseWithPresignedUrl(productSave, false);

    }

    public void delete(UUID id){
        productValidator.deleteValidator(id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InternalException("Internal Server Error"));

        productRepository.delete(product);

    }



}
