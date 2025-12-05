package com.baitap6.services;

import org.springframework.data.jpa.repository.Query;
import com.baitap6.entity.Category;

import java.util.List;
import java.util.Optional;

public interface ICategoryService {

    <S extends Category> S save(S entity);

    Optional<Category> findById(Integer integer);

    void deleteById(Integer integer);

    <S extends Category> List<S> findAll();





    List<Category> search(String name);
}
