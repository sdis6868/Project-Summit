package com.ecommerce.user_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_attributes")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class UserAttribute {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    private String attributeName;

    @Column(columnDefinition = "TEXT")
    private String attributeValue;
}
