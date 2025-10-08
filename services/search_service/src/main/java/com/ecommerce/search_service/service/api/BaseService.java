package com.ecommerce.search_service.service.api;

import org.springframework.data.domain.Page;

public interface BaseService <T,S,R>{

    R create(T requestDTO);
    R update(T requestDTO);
    void delete(S id);
}
