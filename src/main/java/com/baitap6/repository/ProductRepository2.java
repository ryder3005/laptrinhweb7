package com.baitap6.repository;

import com.baitap6.entity.Product2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
@Repository
public interface ProductRepository2 extends JpaRepository<Product2, Long> {
    List<Product2> findByProductNameContaining(String name);
    //Tìm kiếm và Phân trang
    Page<Product2> findByProductNameContaining(String name, Pageable
            pageable);
    Optional<Product2> findByProductName(String name);
    Optional<Product2> findByCreateDate(Date createAt);
}
