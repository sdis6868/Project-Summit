package com.ecommerce.cart_service.repo;
import com.ecommerce.cart_service.entity.Cart;
import com.ecommerce.cart_service.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CartRepository extends JpaRepository<Cart, UUID> {

    Boolean existsByUserId(UUID userId);
    Cart  findByUserId(UUID userId);
}
