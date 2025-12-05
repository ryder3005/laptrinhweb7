package com.baitap6.repository;

import com.baitap6.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer > {



    List<Category> findCategoriesByCategoryNameContaining(String categoryName);


    List<Category> findCategoriesByCategoryNameContainingIgnoreCase(String categoryName);
}