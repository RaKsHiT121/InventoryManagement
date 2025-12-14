package com.assignment.InventoryManagement.Controller;

import com.assignment.InventoryManagement.DTO.CategoryRequestDTO;
import com.assignment.InventoryManagement.DTO.CategoryResponseDTO;
import com.assignment.InventoryManagement.Entity.Category;
import com.assignment.InventoryManagement.Service.CategoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/categories")
@Validated
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping("/{id}")
    public CategoryResponseDTO findById(@PathVariable
                                            @Min(value = 1,message = "id must be atleast 1 and positive") Long id){
        return categoryService.fetchCategory(id);
    }

    @GetMapping()
    public List<CategoryResponseDTO> findAll(){

        return categoryService.getAllCategories();
    }

    @PostMapping()
    public CategoryResponseDTO create(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO){
        return categoryService.insertData(categoryRequestDTO);
    }

    @DeleteMapping("/{id}")
    public CategoryResponseDTO delete(@PathVariable
                           @Min(value = 1,message = "id must be atleast 1 and positive") Long id){
        return categoryService.delete(id);
    }
}
