package com.baitap6.services.Impl;

import com.baitap6.entity.Category2;
import com.baitap6.entity.Product2;
import com.baitap6.repository.ProductRepository2;
import com.baitap6.services.IProductService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;
import java.util.Optional;
@Service
public class ProductService2 implements IProductService2 {
    @Autowired
    ProductRepository2 productRepository;
    @Override
    public List<Product2> findByProductNameContaining(String name) {
        return productRepository.findByProductNameContaining(name);
    }

    @Override
    public Page<Product2> findByProductNameContaining(String name, Pageable pageable) {
        return productRepository.findByProductNameContaining(name, pageable);
    }

    @Override
    public Optional<Product2> findByProductName(String name) {
        return productRepository.findByProductName(name);
    }

    @Override
    public Optional<Product2> findByCreateDate(Date createAt) {
        return productRepository.findByCreateDate(createAt);
    }

    @Override
    public Optional<Product2> findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public <S extends Product2> S save(S entity) {
        if(entity.getProductId() == null) {
            return productRepository.save(entity);
        }else {
            Optional<Product2> opt = findById(entity.getProductId());
            if(opt.isPresent()) {
                if (StringUtils.isEmpty(entity.getImages())) {
                    entity.setImages(opt.get().getImages());
                }else {
//lấy lại images cũ
                    entity.setImages(entity.getImages() );
                }
            }
            return productRepository.save(entity);
        }
    }


    @Override
    public void delete(Product2 product2) {
        productRepository.delete(product2);
    }

    @Override
    public List<Product2> findAll() {
        return productRepository.findAll();
    }
}
