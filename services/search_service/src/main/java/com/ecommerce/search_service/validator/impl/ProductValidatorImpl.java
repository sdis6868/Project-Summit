package com.ecommerce.search_service.validator.impl;
import com.ecommerce.search_service.dto.request.ProductRequestDTO;
import com.ecommerce.search_service.exception.AlreadyExistException;
import com.ecommerce.search_service.exception.ResourceNotFoundException;
import com.ecommerce.search_service.repo.ProductRepository;
import com.ecommerce.search_service.validator.api.ProductValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@Qualifier("ProductValidator")
public class ProductValidatorImpl implements ProductValidator {

    private final ProductRepository productRepository;

    public ProductValidatorImpl(ProductRepository productRepository ) {
        this.productRepository = productRepository;
    }


    public void postValidator(ProductRequestDTO productRequestDTO){


        boolean productExistsByName = productRepository.existsByProductNameAndSupplierId(productRequestDTO.getProductName(), productRequestDTO.getSupplierId());
        if (productExistsByName) {
            throw new AlreadyExistException("Product already exists");
        }
    }
    public void patchValidator(ProductRequestDTO productRequestDTO){
        if (!productRepository.existsById(productRequestDTO.getProductId())) {
            throw new ResourceNotFoundException("Product not found");
        }
    }

    public void deleteValidator(UUID input){
        if (!productRepository.existsById(input)) {
            throw new ResourceNotFoundException("Product not found");
        }
    }
}
