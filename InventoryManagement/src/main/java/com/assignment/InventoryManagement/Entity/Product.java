package com.assignment.InventoryManagement.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//- id (Long)
//- name (unique, required)
//- price (> 0, required)
//- quantity (>= 0)
//- category (must exist)
//- createdAt, updatedAt
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name="unique_name",columnNames = "name")
        }
)
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Positive(message = "price must be >0")
    private Double price;

    @PositiveOrZero(message = "quantity must be >=0")
    @Column(nullable = false)
    private int quantity;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Category category;

}
