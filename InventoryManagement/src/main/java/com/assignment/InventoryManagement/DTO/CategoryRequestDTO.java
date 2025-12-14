package com.assignment.InventoryManagement.DTO;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//- Category name must be unique and not blank
//- Product name must be unique
//- Product price must be > 0
//        - Quantity cannot be negative
//- Category must exist before assigning to a product
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequestDTO {

    @NotBlank(message = "Name can't be empty ")
    private String name;
    private String description;

}
