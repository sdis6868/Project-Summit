package com.ecommerce.user_service.repo;
import com.ecommerce.user_service.entity.UserAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserAttributeRepository extends JpaRepository<UserAttribute, UUID> {

}
