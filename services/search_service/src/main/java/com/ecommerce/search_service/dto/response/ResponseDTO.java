package com.ecommerce.search_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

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

