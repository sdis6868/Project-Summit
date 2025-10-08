package com.ecommerce.product_service.validator.impl;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.exception.AlreadyExistException;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.repo.CategoryRepository;
import com.ecommerce.product_service.validator.api.BaseValidator;
import com.ecommerce.product_service.validator.api.CategoryValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@Qualifier("CategoryValidator")
public class CategoryValidatorImpl implements CategoryValidator {

    private final CategoryRepository categoryRepository;

    public CategoryValidatorImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void getValidator(UUID input) {
        log.debug("Validating existence of category with ID: {}", input);
        if (!categoryRepository.existsById(input)) {
            log.error("Validation failed: Category with ID {} not found", input);
            throw new ResourceNotFoundException("Category not found");
        }
        log.info("Validation passed: Category with ID {} exists", input);
    }

    @Override
    public void postValidator(CategoryRequestDTO categoryRequestDTO) {
        log.debug("Validating new category creation with name: {}", categoryRequestDTO.getCategoryName());
        if (categoryRepository.existsByCategoryName(categoryRequestDTO.getCategoryName())) {
            log.error("Validation failed: Category with name '{}' already exists", categoryRequestDTO.getCategoryName());
            throw new AlreadyExistException("Category already exists");
        }
        log.info("Validation passed: Category name '{}' is available", categoryRequestDTO.getCategoryName());
    }

    @Override
    public void patchValidator(CategoryRequestDTO categoryRequestDTO) {
        log.debug("Validating update for category with ID: {}", categoryRequestDTO.getCategoryId());
        if (!categoryRepository.existsById(categoryRequestDTO.getCategoryId())) {
            log.error("Validation failed: Category with ID {} not found", categoryRequestDTO.getCategoryId());
            throw new ResourceNotFoundException("Category not found");
        }
        log.info("Validation passed: Category with ID {} exists for update", categoryRequestDTO.getCategoryId());
    }

    @Override
    public void patchValidatorWithId(UUID categoryId) {
        log.debug("Validating update by category ID: {}", categoryId);
        if (!categoryRepository.existsById(categoryId)) {
            log.error("Validation failed: Category with ID {} not found", categoryId);
            throw new ResourceNotFoundException("Category not found");
        }
        log.info("Validation passed: Category with ID {} exists for update", categoryId);
    }

    @Override
    public void deleteValidator(UUID input) {
        log.debug("Validating deletion of category with ID: {}", input);
        if (!categoryRepository.existsById(input)) {
            log.error("Validation failed: Category with ID {} not found for deletion", input);
            throw new ResourceNotFoundException("Category not found");
        }
        log.info("Validation passed: Category with ID {} exists for deletion", input);
    }
}
