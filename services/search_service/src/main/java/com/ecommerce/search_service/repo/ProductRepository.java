package com.ecommerce.search_service.repo;

import com.ecommerce.search_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.UUID;

public interface ProductRepository extends ElasticsearchRepository<Product, UUID> {

    boolean existsByProductNameAndSupplierId(String productName, UUID supplierId);

    Page<Product> findByProductNameContainingOrProductDescriptionContaining(
            String productName,
            String productDescription,
            Pageable pageable
    );

    Page<Product> findByCategoryIdAndSupplierId(
            String categoryId,
            String supplierId,
            Pageable pageable
    );

    Page<Product> findByCategoryId(String categoryId, Pageable pageable);

    Page<Product> findBySupplierId(String supplierId, Pageable pageable);
}
