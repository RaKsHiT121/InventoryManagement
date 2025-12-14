package com.assignment.InventoryManagement.Service;

import com.assignment.InventoryManagement.DTO.CategoryRequestDTO;
import com.assignment.InventoryManagement.DTO.CategoryResponseDTO;
import com.assignment.InventoryManagement.Entity.Category;
import com.assignment.InventoryManagement.Entity.Product;
import com.assignment.InventoryManagement.Exception.CategoryNotFound;
import com.assignment.InventoryManagement.Exception.DuplicateName;
import com.assignment.InventoryManagement.Repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;

    public CategoryResponseDTO fetchCategory(Long id){

        Category category=categoryRepository.findById(id).orElseThrow(()->new CategoryNotFound("No category exist for id: "+id));

        return toMap(category);

    }

    public List<CategoryResponseDTO>getAllCategories(){
        return categoryRepository.findAllCategories();
    }


    @Transactional
    public CategoryResponseDTO insertData(CategoryRequestDTO categoryRequestDTO){

        if(categoryRepository.existsByName(categoryRequestDTO.getName())){
            throw new DuplicateName("Category with " +categoryRequestDTO.getName()+" already exist");
        }

        Category category=Category.builder()
                .name(categoryRequestDTO.getName())
                .description(categoryRequestDTO.getDescription())
                .build();

            categoryRepository.save(category);

        return toMap(category);

    }

    @Transactional
    public CategoryResponseDTO delete(Long id){

        if(!categoryRepository.existsById(id)){
            throw new CategoryNotFound("No category exist for id: "+id+" insert data first for deletion");
        }
        Category category=categoryRepository.findById(id).orElseThrow();
        categoryRepository.deleteById(id);
        return toMap(category);
    }

    public CategoryResponseDTO toMap(Category category){
        CategoryResponseDTO categoryResponseDTO=CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription()).
                build();

        return categoryResponseDTO;
    }
}
