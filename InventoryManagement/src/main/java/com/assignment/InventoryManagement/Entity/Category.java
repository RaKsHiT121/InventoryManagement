package com.assignment.InventoryManagement.Entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//1. Category
//- id (Long)
//- name (unique, required)
//- description (optional)

@Builder

@Table(
        uniqueConstraints = {
                @UniqueConstraint(name="unique_Name",columnNames = "name")
        }
)
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;
}
