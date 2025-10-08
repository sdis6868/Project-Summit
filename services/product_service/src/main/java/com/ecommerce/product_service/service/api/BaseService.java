package com.ecommerce.product_service.service.api;

import org.springframework.data.domain.Page;

import java.util.List;

public interface BaseService <T,S,R>{

    R create(T requestDTO);
    R update(T requestDTO);
    void delete(S id);
    R findById(S id);
    Page<R> findAll(int page, int size);
}
