package com.ecommerce.product_service.exception;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public abstract  class BaseException extends RuntimeException {
    private final HttpStatus status;
    private final String message;

    protected BaseException(HttpStatus status, String message) {
        this.status = status;
        this.message = message;
    }
}
