package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dto.response.PageInfoDTO;
import com.ecommerce.product_service.dto.response.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

public abstract class BaseController {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    protected <T> ResponseDTO<T> buildResponse(
            HttpStatus status,
            String message,
            T data,
            PageInfoDTO metaData,
            String traceId
    ) {
        String generatedTraceId = traceId != null ? traceId : UUID.randomUUID().toString();

        logger.info("[{}] [{}] [{}] Response prepared | message: {}, status: {}, traceId: {}",
                getClass().getSimpleName(),
                OffsetDateTime.now(),
                Thread.currentThread().getName(),
                message,
                status.value(),
                generatedTraceId
        );

        return ResponseDTO.<T>builder()
                .timestamp(OffsetDateTime.now())
                .traceId(generatedTraceId)
                .status(status.value())
                .message(message)
                .data(data)
                .metaData(metaData)
                .build();
    }

    protected <T> ResponseDTO<T> ok(T data, PageInfoDTO metaData) {
        return buildResponse(HttpStatus.OK, "Success", data, metaData, null);
    }

    protected <T> ResponseDTO<T> created(T data) {
        return buildResponse(HttpStatus.CREATED, "Created successfully", data, null, null);
    }

    protected <T> ResponseDTO<?> paged(Page<T> pageData) {
        PageInfoDTO metaData = PageInfoDTO.builder()
                .currentPage(pageData.getNumber() + 1)
                .pageSize(pageData.getSize())
                .totalPages(pageData.getTotalPages())
                .totalItems(pageData.getTotalElements())
                .hasNextPage(pageData.hasNext())
                .hasPreviousPage(pageData.hasPrevious())
                .build();

        return buildResponse(HttpStatus.OK, "Success", pageData.getContent(), metaData, null);
    }
}
