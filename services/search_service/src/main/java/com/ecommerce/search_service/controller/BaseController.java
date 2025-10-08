package com.ecommerce.search_service.controller;

import com.ecommerce.search_service.dto.response.PageInfoDTO;
import com.ecommerce.search_service.dto.response.ResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

import java.time.OffsetDateTime;
import java.util.UUID;

public abstract class BaseController {

    protected <T> ResponseDTO<T> buildResponse(HttpStatus status, String message, T data, PageInfoDTO metaData, String traceId) {
        return ResponseDTO.<T>builder()
                .timestamp(OffsetDateTime.now())
                .traceId(traceId != null ? traceId : UUID.randomUUID().toString())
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
