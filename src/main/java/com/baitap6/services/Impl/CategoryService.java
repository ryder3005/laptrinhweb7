package com.baitap6.services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baitap6.entity.Category;
import com.baitap6.repository.CategoryRepository;
import com.baitap6.services.ICategoryService;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService implements ICategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public <S extends Category> S save(S entity) {
        return categoryRepository.save(entity);
    }

    @Override
    public Optional<Category> findById(Integer integer) {
        return categoryRepository.findById(integer);
    }

    @Override
    public void deleteById(Integer integer) {
        categoryRepository.deleteById(integer);
    }

    @Override
    public <S extends Category> List<S> findAll() {
        return (List<S>) categoryRepository.findAll();
    }


    @Override
    public List<Category> search(String name) {
        return categoryRepository.findCategoriesByCategoryNameContainingIgnoreCase(name);
    }

}
