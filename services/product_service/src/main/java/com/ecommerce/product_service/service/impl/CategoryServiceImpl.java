package com.ecommerce.product_service.service.impl;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.dto.response.CategoryResponseDTO;
import com.ecommerce.product_service.entity.Category;
import com.ecommerce.product_service.exception.InternalException;
import com.ecommerce.product_service.mapper.api.CategoryMapper;
import com.ecommerce.product_service.repo.CategoryRepository;
import com.ecommerce.product_service.service.api.CategoryService;
import com.ecommerce.product_service.util.CategoryResponseHelper;
import com.ecommerce.product_service.validator.api.CategoryValidator;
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
@Qualifier("CategoryServiceImpl")
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryValidator categoryValidator;
    private final CategoryMapper categoryMapper;
    private final CategoryResponseHelper categoryResponseHelper;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                               @Qualifier("categoryValidatorImpl") CategoryValidator categoryValidator,
                               @Qualifier("CategoryMapperImpl") CategoryMapper categoryMapper,
                               CategoryResponseHelper categoryResponseHelper) {
        this.categoryRepository = categoryRepository;
        this.categoryValidator = categoryValidator;
        this.categoryMapper = categoryMapper;
        this.categoryResponseHelper = categoryResponseHelper;
    }

    @Override
    public CategoryResponseDTO create(CategoryRequestDTO requestDTO) {
        log.info("Creating new category with name: {}", requestDTO.getCategoryName());
        categoryValidator.postValidator(requestDTO);

        Category category = categoryMapper.dtoToEntity(requestDTO);

        String imageId = UUID.randomUUID().toString();
        category.setImgUrl(imageId);

        Category savedCategory = categoryRepository.save(category);
        log.info("Category created successfully with ID: {}", savedCategory.getCategoryId());
        return categoryResponseHelper.toCategoryResponseWithPresignedUrl(savedCategory, true);
    }

    @Override
    public CategoryResponseDTO update(CategoryRequestDTO requestDTO) {
        log.info("Updating category with ID: {}", requestDTO.getCategoryId());
        categoryValidator.patchValidator(requestDTO);

        Category category = categoryMapper.dtoToEntityUpdate(requestDTO);
        Category savedCategory = categoryRepository.save(category);
        log.info("Category updated successfully with ID: {}", savedCategory.getCategoryId());
        return categoryResponseHelper.toCategoryResponseWithPresignedUrl(savedCategory, false);
    }

    @Override
    public void delete(UUID id) {
        log.warn("Attempting to delete category with ID: {}", id);
        categoryValidator.deleteValidator(id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Category with ID {} not found for deletion", id);
                    return new InternalException("Category not found");
                });

        categoryRepository.delete(category);
        log.info("Category deleted successfully with ID: {}", id);
    }

    @Override
    public CategoryResponseDTO findById(UUID id) {
        log.debug("Fetching category with ID: {}", id);
        categoryValidator.getValidator(id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Category with ID {} not found", id);
                    return new InternalException("Category not found");
                });


        log.info("Category fetched successfully with ID: {}", id);
        return categoryResponseHelper.toCategoryResponseWithPresignedUrl(category, false);
    }

    @Override
    public Page<CategoryResponseDTO> findAll(int page, int size) {
        log.debug("Fetching all categories with pagination - page: {}, size: {}", page, size);
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Category> categories = categoryRepository.findAll(pageRequest);

        return categories.map(category -> categoryResponseHelper.toCategoryResponseWithPresignedUrl(category, false));

    }

    @Override
    public Page<CategoryResponseDTO> findAll(int page, int size, UUID stewardId) {
        log.debug("Fetching categories with pagination - page: {}, size: {}", page, size);
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Category> categories = categoryRepository.findByStewardId(stewardId, pageRequest);

        return categories.map(category -> categoryResponseHelper.toCategoryResponseWithPresignedUrl(category, false));

    }
}
