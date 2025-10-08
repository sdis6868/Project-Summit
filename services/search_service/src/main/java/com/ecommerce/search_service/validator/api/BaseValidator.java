package com.ecommerce.search_service.validator.api;

public interface BaseValidator<T,S> {

    public void postValidator(T input);
    public void patchValidator(T input);
    public void deleteValidator(S input);
}
