package com.ecommerce.product_service.repo;
import com.ecommerce.product_service.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    Boolean existsByCategoryName(String categoryName);
    Page<Category> findByStewardId(UUID stewardId, Pageable pageable);

}
