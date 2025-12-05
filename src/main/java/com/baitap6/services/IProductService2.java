package com.baitap6.services;

import com.baitap6.entity.Category2;
import com.baitap6.entity.Product2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface IProductService2 {
    List<Product2> findByProductNameContaining(String name);
    //Tìm kiếm và Phân trang
    Page<Product2> findByProductNameContaining(String name, Pageable
            pageable);
    Optional<Product2> findByProductName(String name);
    Optional<Product2> findByCreateDate(Date createAt);

    Optional<Product2> findById(Long id);

    <S extends Product2> S save(S entity);
    void delete(Product2 product2);

    Object findAll();
}
