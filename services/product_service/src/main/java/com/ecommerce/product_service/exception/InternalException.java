package com.ecommerce.product_service.exception;

import org.springframework.http.HttpStatus;

public class InternalException extends BaseException
{
    public InternalException(String message)
    {
        super(HttpStatus.INTERNAL_SERVER_ERROR, message);
    }
}
