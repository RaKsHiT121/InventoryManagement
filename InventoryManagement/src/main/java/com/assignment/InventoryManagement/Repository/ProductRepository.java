package com.assignment.InventoryManagement.Repository;

import com.assignment.InventoryManagement.DTO.ProductResponseDTO;
import com.assignment.InventoryManagement.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {


    public boolean existsByName(String name);
//    private Long id;
//    private String name;
//    private Double price;
//    private Long quantity;
//    private LocalDateTime createdAt;
//    private LocalDateTime updatedAt;
//    private Long  categoryId;
//    private String categoryName;
    @Query(value = "select new com.assignment.InventoryManagement.DTO.ProductResponseDTO(p.id,p.name," +
            "p.price,p.quantity,p.createdAt,p.updatedAt," +
            "p.category.id,p.category.name) from Product p where (" +
            ":categoryId is null or p.category.id=:categoryId) and (:minPrice is null or p.price>=:minPrice) " +
            "and (:maxPrice is null or p.price<=:maxPrice)")
    public List<ProductResponseDTO>findWithFilters(@Param("categoryId") Long categoryId, @Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);
}
