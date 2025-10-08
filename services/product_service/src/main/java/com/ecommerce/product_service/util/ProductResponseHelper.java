package com.ecommerce.product_service.util;
import com.ecommerce.product_service.dto.response.ProductResponseDTO;
import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.mapper.api.ProductMapper;
import com.ecommerce.product_service.service.impl.S3Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class ProductResponseHelper {

    private static final Duration PRESIGNED_URL_PUT_DURATION = Duration.ofMinutes(30);
    private static final Duration PRESIGNED_URL_GET_DURATION = Duration.ofMinutes(400);

    private final ProductMapper productMapper;
    private final S3Service s3Service;

    public ProductResponseHelper(ProductMapper productMapper, S3Service s3Service) {
        this.productMapper = productMapper;
        this.s3Service = s3Service;
    }

    public ProductResponseDTO toProductResponseWithPresignedUrl(Product product, boolean isPutUrl) {
        ProductResponseDTO dto = productMapper.entityToResponseDto(product);
        if (product.getImgUrl() != null && !product.getImgUrl().isEmpty()) {
            String url = isPutUrl
                    ? s3Service.generatePresignedPutUrl(product.getImgUrl(), PRESIGNED_URL_PUT_DURATION)
                    : s3Service.generatePresignedGetUrl(product.getImgUrl(), PRESIGNED_URL_GET_DURATION);
            dto.setImgUrl(url);
        }
        log.debug("Prepared ProductResponseDTO with presigned URL for productId: {}", product.getProductId());
        return dto;
    }
}
