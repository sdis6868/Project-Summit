package com.ecommerce.product_service.exception;

import com.ecommerce.product_service.dto.response.ResponseDTO;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@Slf4j
public class GlobalGraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {

        String traceId = UUID.randomUUID().toString();
        OffsetDateTime timestamp = OffsetDateTime.now();

        ResponseDTO<Object> response;

        if (ex instanceof BaseException baseEx) {
            response = ResponseDTO.builder()
                    .timestamp(timestamp)
                    .traceId(traceId)
                    .status(baseEx.getStatus().value())
                    .message(baseEx.getMessage())
                    .data(null)
                    .metaData(null)
                    .build();

        } else if (ex instanceof MethodArgumentNotValidException validationEx) {
            response = ResponseDTO.builder()
                    .timestamp(timestamp)
                    .traceId(traceId)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message("Validation Failed")
                    .data(null)
                    .metaData(null)
                    .build();

        } else if (ex instanceof BindException bindEx) {
            response = ResponseDTO.builder()
                    .timestamp(timestamp)
                    .traceId(traceId)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message("Invalid Input")
                    .data(null)
                    .metaData(null)
                    .build();

        } else {
            response = ResponseDTO.builder()
                    .timestamp(timestamp)
                    .traceId(traceId)
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message(ex.getMessage() != null ? ex.getMessage() : "Internal Server Error")
                    .data(null)
                    .metaData(null)
                    .build();
        }

        Map<String, Object> extensions = new HashMap<>();
        extensions.put("timestamp", response.getTimestamp());
        extensions.put("traceId", response.getTraceId());
        extensions.put("status", response.getStatus());
        extensions.put("message", response.getMessage());
        extensions.put("data", response.getData());
        extensions.put("metaData", response.getMetaData());

        log.error("[GraphQL-Exception] [{}] at {} | traceId: {}, path: {}, status: {}, message: {}",
                ex.getClass().getSimpleName(),
                timestamp,
                traceId,
                env != null ? env.getExecutionStepInfo().getPath().toString() : "N/A",
                response.getStatus(),
                response.getMessage(),
                ex
        );

        return GraphqlErrorBuilder.newError()
                .message(response.getMessage())
                .extensions(extensions)
                .build();
    }
}
