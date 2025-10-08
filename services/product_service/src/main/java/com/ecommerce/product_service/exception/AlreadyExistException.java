package com.ecommerce.product_service.exception;

import org.springframework.http.HttpStatus;

public class AlreadyExistException extends BaseException
{
    public AlreadyExistException(String message)
    {
        super(HttpStatus.CONFLICT, message);
    }
}
