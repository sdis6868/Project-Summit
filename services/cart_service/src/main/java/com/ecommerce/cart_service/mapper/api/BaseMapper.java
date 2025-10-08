package com.ecommerce.cart_service.mapper.api;

public interface BaseMapper<T,S,R> {

    public S dtoToEntity(T dto);
    public T entityToDto(S entity);
    public R entityToResponseDto(S entity);
}
