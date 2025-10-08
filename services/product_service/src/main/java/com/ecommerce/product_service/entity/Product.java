package com.ecommerce.product_service.entity;

import com.ecommerce.product_service.util.Status;
import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(
        name = "products",
        indexes = {
                @Index(name = "idx_product_status", columnList = "status")
        },
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"product_name", "category_id", "supplier_id"})
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Product {

    @Id
    @GeneratedValue
    @EqualsAndHashCode.Include
    @Column(updatable = false, nullable = false, columnDefinition = "uuid")
    private UUID productId;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String productDescription;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Double discount;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Enumerated(EnumType.STRING)
    @Column( nullable = false)
    private Status status;

    @Column( nullable = false)
    private UUID supplierId;

    @Column(nullable = false, updatable = false)
    private Timestamp createdAt;

    @Column(nullable = false)
    private Timestamp updatedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column()
    private UUID stewardId;

    @Column(length = 2000)
    private String stewardReason;

    @Column(length = 2000)
    private String imgUrl;
}
