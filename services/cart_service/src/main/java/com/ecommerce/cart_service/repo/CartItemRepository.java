package com.ecommerce.cart_service.repo;

import com.ecommerce.cart_service.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CartItemRepository extends JpaRepository<CartItem, UUID> {
    void removeByItemId(UUID cartId);
    boolean existsByItemId(UUID itemId);
    List<CartItem> findByCart_CartId(UUID cartCartId);
    boolean existsByProductIdAndCart_CartId(UUID productId,UUID cartId);

}
