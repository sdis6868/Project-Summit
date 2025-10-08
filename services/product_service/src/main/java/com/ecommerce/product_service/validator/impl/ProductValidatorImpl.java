package com.ecommerce.product_service.validator.impl;
import com.ecommerce.product_service.dto.request.ProductRequestDTO;
import com.ecommerce.product_service.exception.AlreadyExistException;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.repo.CategoryRepository;
import com.ecommerce.product_service.repo.ProductRepository;
import com.ecommerce.product_service.validator.api.BaseValidator;
import com.ecommerce.product_service.validator.api.ProductValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@Qualifier("ProductValidator")
public class ProductValidatorImpl implements ProductValidator {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductValidatorImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void getValidator(UUID input) {
        log.debug("Validating existence of product with ID: {}", input);
        if (!productRepository.existsById(input)) {
            log.error("Validation failed: Product with ID {} not found", input);
            throw new ResourceNotFoundException("Product not found");
        }
        log.info("Validation passed: Product with ID {} exists", input);
    }

    @Override
    public void postValidator(ProductRequestDTO productRequestDTO) {
        log.debug("Validating new product creation with name: {} and supplier ID: {}",
                productRequestDTO.getProductName(), productRequestDTO.getSupplierId());

        boolean categoryExists = categoryRepository.existsById(productRequestDTO.getCategoryId());
        if (!categoryExists) {
            log.error("Validation failed: Category with ID {} not found", productRequestDTO.getCategoryId());
            throw new ResourceNotFoundException("Category not found");
        }

        boolean productExistsByName = productRepository.existsByProductName(productRequestDTO.getProductName());
        boolean productExistsBySupplierId = productRepository.existsBySupplierId(productRequestDTO.getSupplierId());

        if (productExistsByName && productExistsBySupplierId) {
            log.error("Validation failed: Product with name '{}' already exists for supplier ID {}",
                    productRequestDTO.getProductName(), productRequestDTO.getSupplierId());
            throw new AlreadyExistException("Product already exists");
        }

        log.info("Validation passed: Product '{}' for supplier ID {} can be created",
                productRequestDTO.getProductName(), productRequestDTO.getSupplierId());
    }

    @Override
    public void patchValidator(ProductRequestDTO productRequestDTO) {
        log.debug("Validating update for product with ID: {}", productRequestDTO.getProductId());
        if (!productRepository.existsById(productRequestDTO.getProductId())) {
            log.error("Validation failed: Product with ID {} not found", productRequestDTO.getProductId());
            throw new ResourceNotFoundException("Product not found");
        }
        log.info("Validation passed: Product with ID {} exists for update", productRequestDTO.getProductId());
    }

    @Override
    public void patchValidatorWithId(UUID productId) {
        log.debug("Validating update by product ID: {}", productId);
        if (!productRepository.existsById(productId)) {
            log.error("Validation failed: Product with ID {} not found", productId);
            throw new ResourceNotFoundException("Product not found");
        }
        log.info("Validation passed: Product with ID {} exists for update", productId);
    }

    @Override
    public void deleteValidator(UUID input) {
        log.debug("Validating deletion of product with ID: {}", input);
        if (!productRepository.existsById(input)) {
            log.error("Validation failed: Product with ID {} not found for deletion", input);
            throw new ResourceNotFoundException("Product not found");
        }
        log.info("Validation passed: Product with ID {} exists for deletion", input);
    }
}
