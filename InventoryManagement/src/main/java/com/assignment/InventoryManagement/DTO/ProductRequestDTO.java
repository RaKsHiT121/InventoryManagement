package com.assignment.InventoryManagement.DTO;

import com.assignment.InventoryManagement.Entity.Category;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
//- Category name must be unique and not blank
//- Product name must be unique
//- Product price must be > 0
//        - Quantity cannot be negative
//- Category must exist before assigning to a product
@Getter@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ProductRequestDTO {

    @NotBlank(message = "Name can't be empty ")
    private String name;

    @Positive(message = "Price should be always greater than 0")
    private Double price;

    @Min(value = 0,message = "Quantity cannot be negative")
    private int quantity;

    @NotNull(message = "CategoryId can't be empty ")
    private Long categoryId;
}
