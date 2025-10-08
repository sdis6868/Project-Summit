package com.ecommerce.cart_service.validator.api;

public interface BaseValidator<T,S,R> {

    public void addItem(T cart, S requestDto);
    public void removeItem(T cart,R itemId);
    public void updateItem(T cart,R itemId);
    public void getItem(T cart);
    public void getItemDetails(T cart,R itemId);


}
