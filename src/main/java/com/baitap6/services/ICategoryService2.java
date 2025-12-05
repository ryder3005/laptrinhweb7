package com.baitap6.services;

import com.baitap6.entity.Category2;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public interface ICategoryService2 {
    void delete(Category2 entity);
    void deleteById(Long id);
    long count();
    <S extends Category2> Optional<S> findOne(Example<S> example);
    Optional<Category2> findById(Long id);
    List<Category2> findAllById(Iterable<Long> ids);
    List<Category2> findAll(Sort sort);
    Page<Category2> findAll(Pageable pageable);
    List<Category2> findAll();
    Optional<Category2> findByCategoryName(String name);
    <S extends Category2> S save(S entity);
    Page<Category2> findByCategoryNameContaining(String name, Pageable pageable);
    List<Category2> findByCategoryNameContaining(String name);
}
