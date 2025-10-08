package com.ecommerce.user_service.service.api;
import com.ecommerce.user_service.util.Role;
import org.springframework.data.domain.Page;

public interface BaseService <T,S,R>{

    R create(T requestDTO);
    R update(T requestDTO);
    void delete(S id);
    R findById(S id);
    Page<R> findAll(Role userRole, int page, int size);
}
