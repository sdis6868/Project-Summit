package com.ecommerce.user_service.repo;

import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.util.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Boolean existsByEmail(String email);
    Page<User> findByRole(Role role, Pageable pageable);
}
