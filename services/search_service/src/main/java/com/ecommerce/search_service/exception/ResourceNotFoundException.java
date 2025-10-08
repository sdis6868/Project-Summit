package com.ecommerce.search_service.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BaseException
{
    public ResourceNotFoundException(String message)
    {
        super(HttpStatus.NOT_FOUND, message);
    }
}
