package com.ecommerce.cart_service.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "cart",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id"})
        }
)

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cart {

    @Id
    @GeneratedValue
    private UUID cartId;

    @Column(nullable = false, updatable = false)
    private UUID userId;

    @Column(nullable = false, updatable = false)
    private String createdAt;
    @Column(nullable = false)
    private String updatedAt;
}

