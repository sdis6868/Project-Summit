package com.ecommerce.product_service.mapper.impl;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.dto.response.CategoryResponseDTO;
import com.ecommerce.product_service.entity.Category;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.mapper.api.CategoryMapper;
import com.ecommerce.product_service.repo.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Optional;

@Component
@Qualifier("CategoryMapperImpl")
public class CategoryMapperImpl implements CategoryMapper {

    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    public CategoryMapperImpl(ModelMapper modelMapper, CategoryRepository categoryRepository) {
        this.modelMapper = modelMapper;
        this.categoryRepository = categoryRepository;
    }

    public Category dtoToEntity(CategoryRequestDTO categoryRequestDTO) {
        Category category = modelMapper.map(categoryRequestDTO, Category.class);
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        category.setCreatedAt(timestamp);
        category.setUpdatedAt(timestamp);

        return category;
    }


    public Category dtoToEntityUpdate(CategoryRequestDTO categoryRequestDTO){
        Optional<Category> existingCategoryOpt = categoryRepository.findById(categoryRequestDTO.getCategoryId());
        if (existingCategoryOpt.isPresent()) {
            Category existingCategory = existingCategoryOpt.get();

            modelMapper.getConfiguration().setSkipNullEnabled(true);
            modelMapper.map(categoryRequestDTO, existingCategory);
            existingCategory.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
            return existingCategory;
        } else {
            throw new ResourceNotFoundException("Category not found with id");
        }

    }


    public CategoryRequestDTO entityToDto(Category category){
        return modelMapper.map(category, CategoryRequestDTO.class);
    }
    public CategoryResponseDTO entityToResponseDto(Category category){
        return modelMapper.map(category, CategoryResponseDTO.class);
    }

}
