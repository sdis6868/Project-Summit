package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dto.request.CategoryRequestDTO;
import com.ecommerce.product_service.dto.response.CategoryResponseDTO;
import com.ecommerce.product_service.dto.response.ResponseDTO;
import com.ecommerce.product_service.service.api.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.UUID;

@Controller
public class CategoryController extends BaseController {

    private final CategoryService categoryService;

    public CategoryController(@Qualifier("CategoryServiceImpl") CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // ------------------- Queries -------------------

    @QueryMapping
    public ResponseDTO<?> getCategories(@Argument int page, @Argument int size) {
        Page<CategoryResponseDTO> categoryPage = categoryService.findAll(page-1, size);
        return paged(categoryPage);
    }

    @QueryMapping
    public ResponseDTO<?> getCategoriesBySteward(@Argument int page, @Argument int size, @Argument UUID stewardId) {
        Page<CategoryResponseDTO> categoryPage = categoryService.findAll(page-1, size, stewardId);
        return paged(categoryPage);
    }

    @QueryMapping
    public ResponseDTO<CategoryResponseDTO> getCategoryById(@Valid @Argument UUID categoryId) {
        CategoryResponseDTO categoryResponseDTO = categoryService.findById(categoryId);
        return ok(categoryResponseDTO, null);
    }

    // ------------------- Mutations -------------------

    @MutationMapping
    public ResponseDTO<CategoryResponseDTO> createCategory(@Valid @Argument("input") CategoryRequestDTO categoryDTO) {
        CategoryResponseDTO categoryResponseDTO = categoryService.create(categoryDTO);
        return created(categoryResponseDTO);
    }

    @MutationMapping
    public ResponseDTO<CategoryResponseDTO> updateCategory(@Valid @Argument("input") CategoryRequestDTO categoryDTO) {
        CategoryResponseDTO categoryResponseDTO = categoryService.update(categoryDTO);
        return ok(categoryResponseDTO, null);
    }

    @MutationMapping
    public ResponseDTO<Void> deleteCategory(@Valid @Argument UUID categoryId) {
        categoryService.delete(categoryId);
        return ok(null, null);
    }
}
