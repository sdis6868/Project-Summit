package com.ecommerce.product_service.validator.api;

public interface BaseValidator<T,S> {

    public void getValidator(S input);
    public void postValidator(T input);
    public void patchValidator(T input);
    public void patchValidatorWithId(S input);
    public void deleteValidator(S input);
}
