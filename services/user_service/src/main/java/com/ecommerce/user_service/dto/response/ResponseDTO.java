package com.ecommerce.user_service.dto.response;

import com.ecommerce.user_service.entity.User;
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
    private T user;
    private PageInfoDTO metaData;
}

