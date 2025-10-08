package com.ecommerce.product_service.util;
import com.ecommerce.product_service.dto.response.CategoryResponseDTO;
import com.ecommerce.product_service.entity.Category;
import com.ecommerce.product_service.mapper.api.CategoryMapper;
import com.ecommerce.product_service.service.impl.S3Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class CategoryResponseHelper {

    private static final Duration PRESIGNED_URL_PUT_DURATION = Duration.ofMinutes(30);
    private static final Duration PRESIGNED_URL_GET_DURATION = Duration.ofMinutes(400);

    private final CategoryMapper categoryMapper;
    private final S3Service s3Service;

    public CategoryResponseHelper(CategoryMapper categoryMapper, S3Service s3Service) {
        this.categoryMapper = categoryMapper;
        this.s3Service = s3Service;
    }

    public CategoryResponseDTO toCategoryResponseWithPresignedUrl(Category category, boolean isPutUrl) {
        CategoryResponseDTO dto = categoryMapper.entityToResponseDto(category);
        if (category.getImgUrl() != null && !category.getImgUrl().isEmpty()) {
            String url = isPutUrl
                    ? s3Service.generatePresignedPutUrl(category.getImgUrl(), PRESIGNED_URL_PUT_DURATION)
                    : s3Service.generatePresignedGetUrl(category.getImgUrl(), PRESIGNED_URL_GET_DURATION);
            dto.setImgUrl(url);
        }
        log.debug("Prepared CategoryResponseDTO with presigned URL for categoryId: {}", category.getCategoryId());
        return dto;
    }
}
