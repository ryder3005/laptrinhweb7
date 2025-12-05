package com.baitap6.repository;

import com.baitap6.entity.Category;
import com.baitap6.entity.Category2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository2  extends JpaRepository<Category2, Long > {
    List<Category2> findByCategoryNameContaining(String categoryName);
    Page<Category2> findByCategoryNameContaining(String categoryName, Pageable pageable);
    Optional<Category2> findByCategoryName(String name);
    
}
