package com.ecommerce.product_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDTO<T> {

    private OffsetDateTime timestamp;
    private String traceId;
    private int status;
    private String message;
    private T data;
    private PageInfoDTO metaData;
}

