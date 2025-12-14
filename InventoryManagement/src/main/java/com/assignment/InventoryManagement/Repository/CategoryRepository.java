package com.assignment.InventoryManagement.Repository;

import com.assignment.InventoryManagement.DTO.CategoryResponseDTO;
import com.assignment.InventoryManagement.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    @Query(value= "select new com.assignment.InventoryManagement.DTO.CategoryResponseDTO(c.id,c.name,c.description) from Category c")
    public List<CategoryResponseDTO> findAllCategories();

    public boolean existsByName(String name);

}
