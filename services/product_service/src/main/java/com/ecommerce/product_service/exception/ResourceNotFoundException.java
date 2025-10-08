package com.ecommerce.product_service.exception;

import com.ecommerce.product_service.util.VarList;
import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BaseException
{
    public ResourceNotFoundException(String message)
    {
        super(HttpStatus.NOT_FOUND, message);
    }
}
