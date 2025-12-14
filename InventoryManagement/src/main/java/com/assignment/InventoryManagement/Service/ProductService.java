package com.assignment.InventoryManagement.Service;

import com.assignment.InventoryManagement.DTO.ProductRequestDTO;
import com.assignment.InventoryManagement.DTO.ProductResponseDTO;
import com.assignment.InventoryManagement.Entity.Category;
import com.assignment.InventoryManagement.Entity.Product;
import com.assignment.InventoryManagement.Exception.CategoryNotFound;
import com.assignment.InventoryManagement.Exception.DuplicateName;
import com.assignment.InventoryManagement.Exception.ProductNotFound;
import com.assignment.InventoryManagement.Repository.CategoryRepository;
import com.assignment.InventoryManagement.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    CategoryRepository categoryRepository;
    @Autowired
    ProductRepository productRepository;

    public ProductResponseDTO fetchById(Long id){
        Product product=productRepository.findById(id).orElseThrow(()->
                new ProductNotFound(" No product exist for id: "+id));

        return toMapDTO(product);

    }

    public List<ProductResponseDTO> getAll(Long categoryId,Double minPrice,Double maxPrice){
        return productRepository.findWithFilters(categoryId,minPrice,maxPrice);
    }

    @Transactional
    public ProductResponseDTO delete(Long id){
        if(!productRepository.existsById(id)) {
            throw new ProductNotFound("No Product found for id: " + id);
        }
        Product product=productRepository.findById(id).orElseThrow();
        productRepository.deleteById(id);
        return toMapDTO(product);
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO productRequestDTO){
        Product product=productRepository.findById(id).orElseThrow(() -> new ProductNotFound("No Product found for id: "+id));

        Category category=categoryRepository.findById(productRequestDTO.getCategoryId()).orElseThrow(()-> new CategoryNotFound("No Category found for id: "+productRequestDTO.getCategoryId()));

        product.setName(productRequestDTO.getName());
        product.setCategory(category);
        product.setPrice(productRequestDTO.getPrice());
        product.setQuantity(productRequestDTO.getQuantity());
        product.setUpdatedAt(LocalDateTime.now());


        return toMapDTO(product);
    }

    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO){

        if(productRepository.existsByName(productRequestDTO.getName())){
            throw new DuplicateName("Name already exist in Product change name: "+productRequestDTO.getName());
        }

        Category category=categoryRepository.findById(productRequestDTO.getCategoryId()).
                orElseThrow(()-> new CategoryNotFound("No category exist for id: "+productRequestDTO.getCategoryId()));

        Product product= Product.builder()
                .name(productRequestDTO.getName())
                .price(productRequestDTO.getPrice())
                .quantity(productRequestDTO.getQuantity())
                .category(category).build();

        productRepository.save(product);
        return toMapDTO(product);
    }

    public ProductResponseDTO toMapDTO(Product product){
        ProductResponseDTO productResponseDTO= ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();

        return productResponseDTO;
    }

}
