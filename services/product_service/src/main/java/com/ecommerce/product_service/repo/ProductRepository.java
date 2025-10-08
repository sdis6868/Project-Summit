package com.ecommerce.product_service.repo;

import com.ecommerce.product_service.entity.Product;
import com.ecommerce.product_service.util.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {


    boolean existsByProductName(String productName);
    boolean existsBySupplierId(UUID supplierId);
    Page<Product> findByCategory_CategoryIdAndStatus(UUID categoryId, Status status, Pageable pageable);
    Page<Product> findBySupplierId(UUID supplierId, Pageable pageable);
    Page<Product> findByStatus(Status productStatus, Pageable pageable);
    Page<Product> findByStewardId(UUID stewardId, Pageable pageable);


}
