package com.baitap6.services.Impl;

import com.baitap6.entity.Category2;
import com.baitap6.repository.CategoryRepository;
import com.baitap6.repository.CategoryRepository2;
import com.baitap6.services.ICategoryService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;
import java.util.Optional;
@Service
public class CategoryService2 implements ICategoryService2 {
    @Autowired
    CategoryRepository2 categoryRepository;

    @Override
    public void delete(Category2 entity) {
        categoryRepository.delete(entity);
    }

    @Override
    public void deleteById(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public long count() {
        return categoryRepository.count();
    }

    @Override
    public <S extends Category2> Optional<S> findOne(Example<S> example) {
        return categoryRepository.findOne(example);
    }

    @Override
    public Optional<Category2> findById(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public List<Category2> findAllById(Iterable<Long> ids) {
        return categoryRepository.findAllById(ids);
    }

    @Override
    public List<Category2> findAll(Sort sort) {
        return categoryRepository.findAll(sort);
    }

    @Override
    public Page<Category2> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }

    @Override
    public List<Category2> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<Category2> findByCategoryName(String name) {
        return categoryRepository.findByCategoryName(name);
    }

    @Override
    public <S extends Category2> S save(S entity) {
        if(entity.getCategoryId() == null) {
            return categoryRepository.save(entity);
        }else {
            Optional<Category2> opt = findById(entity.getCategoryId());
            if(opt.isPresent()) {
                if (StringUtils.isEmpty(entity.getIcon())) {
                    entity.setIcon(opt.get().getIcon());
                }else {
//lấy lại images cũ
                    entity.setIcon(entity.getIcon());
                }
            }
            return categoryRepository.save(entity);
    }}

    @Override
    public Page<Category2> findByCategoryNameContaining(String name, Pageable pageable) {
        return categoryRepository.findByCategoryNameContaining(name, pageable);

    }

    @Override
    public List<Category2> findByCategoryNameContaining(String name) {
        return categoryRepository.findByCategoryNameContaining(name);
    }
}
