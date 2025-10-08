package com.ecommerce.product_service.service.impl;
import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.exception.InternalException;
import com.ecommerce.product_service.mapper.api.ProductMapper;
import com.ecommerce.product_service.repo.ProductRepository;
import com.ecommerce.product_service.service.api.ProductService;
import com.ecommerce.product_service.util.ProductResponseHelper;
import com.ecommerce.product_service.util.Status;
import com.ecommerce.product_service.validator.api.ProductValidator;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
@Transactional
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
                              ProductResponseHelper productResponseHelper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.productValidator = productValidator;
        this.s3Service = s3Service;
        this.productResponseHelper = productResponseHelper;
    }

    @Override
    public ProductResponseDTO create(ProductRequestDTO requestDTO) {
        log.info("Creating new product with name: {}", requestDTO.getProductName());
        productValidator.postValidator(requestDTO);

        Product product = productMapper.dtoToEntity(requestDTO);

        String imageId = UUID.randomUUID().toString();
        product.setImgUrl(imageId);

        Product savedProduct = productRepository.save(product);

        ProductResponseDTO response = productResponseHelper.toProductResponseWithPresignedUrl(savedProduct, true);
        log.info("Product created successfully with ID: {}", savedProduct.getProductId());
        return response;
    }

    @Override
    public ProductResponseDTO update(ProductRequestDTO requestDTO) {
        log.info("Updating product with ID: {}", requestDTO.getProductId());
        productValidator.patchValidator(requestDTO);

        Product product = productMapper.dtoToEntityUpdate(requestDTO);
        Product savedProduct = productRepository.save(product);

        ProductResponseDTO response = productResponseHelper.toProductResponseWithPresignedUrl(savedProduct, true);
        log.info("Product updated successfully with ID: {}", savedProduct.getProductId());
        return response;
    }

    @Override
    public void delete(UUID id) {
        log.warn("Attempting to delete product with ID: {}", id);
        productValidator.deleteValidator(id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InternalException("Product not found"));

        productRepository.delete(product);
        log.info("Product deleted successfully with ID: {}", id);
    }

    @Override
    public ProductResponseDTO updateStatus(UUID productId, Status status, UUID stewardId, String stewardReason) {
        log.info("Updating status for product ID: {}", productId);
        productValidator.patchValidatorWithId(productId);

        Product product = productMapper.dtoToEntityUpdateWithId(productId, status, stewardId, stewardReason);
        Product savedProduct = productRepository.save(product);

        ProductResponseDTO response = productResponseHelper.toProductResponseWithPresignedUrl(savedProduct, false);
        log.info("Product status updated successfully for ID: {}", savedProduct.getProductId());
        return response;

    }

    @Override
    public ProductResponseDTO findById(UUID id) {
        log.debug("Fetching product with ID: {}", id);
        productValidator.getValidator(id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InternalException("Product not found"));

        ProductResponseDTO response = productResponseHelper.toProductResponseWithPresignedUrl(product, false);
        log.info("Product fetched successfully with ID: {}", id);
        return response;
    }

    @Override
    public Page<ProductResponseDTO> findAll(int page, int size) {
        log.debug("Fetching all products with pagination - page: {}, size: {}", page, size);
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageRequest);

        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));
    }

    @Override
    public Page<ProductResponseDTO> getAllByCategory(UUID categoryId, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Product> products = productRepository.findByCategory_CategoryIdAndStatus(
                categoryId, Status.ACCEPTED, pageRequest
        );


        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));

    }

    @Override
    public Page<ProductResponseDTO> getAllByStatus(Status status, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Product> products = productRepository.findByStatus(status, pageRequest);

        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));

    }

    @Override
    public Page<ProductResponseDTO> getAllBySupplierId(UUID supplierId, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Product> products = productRepository.findBySupplierId(supplierId, pageRequest);

        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));

    }

    @Override
    public Page<ProductResponseDTO> getAllByStewardId(UUID stewardId, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Product> products = productRepository.findByStewardId(stewardId, pageRequest);

        return products.map(product -> productResponseHelper.toProductResponseWithPresignedUrl(product, false));

    }
}
