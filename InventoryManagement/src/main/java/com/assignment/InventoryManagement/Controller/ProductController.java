package com.assignment.InventoryManagement.Controller;

import com.assignment.InventoryManagement.DTO.ProductRequestDTO;
import com.assignment.InventoryManagement.DTO.ProductResponseDTO;
import com.assignment.InventoryManagement.Service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@Validated
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/{id}")
    public ProductResponseDTO fetch(@PathVariable @Min(value=1,message = "id must be +ve ")
                                        Long id){
        return productService.fetchById(id);
    }

    @GetMapping()
    public List<ProductResponseDTO> listAll(@RequestParam(required = false)
                                                @Min(value = 1,message = "id must be atleast 1 and positive")
                                                Long categoryId,
                                            @RequestParam(required = false)
                                                @Positive(message = "MinPrice must be positive") Double minPrice,
                                            @RequestParam(required = false)
                                                @Positive(message = "MaxPrice must be Positive") Double maxPrice){
        return productService.getAll(categoryId,minPrice,maxPrice);
    }

    @PostMapping()
    public ProductResponseDTO create(@Valid @RequestBody ProductRequestDTO productRequestDTO){
        return productService.createProduct(productRequestDTO);
    }
    @PutMapping("/{id}")
    public ProductResponseDTO update(@PathVariable
                                         @Min(value = 1,message = "id must be atleast 1 and positive") Long id,
                                     @Valid @RequestBody ProductRequestDTO productRequestDTO){
        return productService.update(id,productRequestDTO);
    }

    @DeleteMapping("/{id}")
    public ProductResponseDTO delete(@PathVariable
                             @Min(value = 1,message = "id must be atleast 1 and positive") Long id){
        return productService.delete(id);
    }

}
