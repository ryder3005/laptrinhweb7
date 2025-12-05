package com.baitap6.controller;

import com.baitap6.entity.Product2;
import com.baitap6.entity.Category2;
import com.baitap6.model.Response;
import com.baitap6.services.IProductService2;
import com.baitap6.services.ICategoryService2;
import com.baitap6.services.IProductService2;
import com.baitap6.services.IStorageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/product2")
public class ProductAPIController2 {

    @Autowired
    IProductService2 productService;

    @Autowired
    ICategoryService2 categoryService;

    @Autowired
    IStorageService storageService;

    // ================================
    // 1) GET ALL PRODUCTS
    // ================================
    @GetMapping
    public ResponseEntity<Response> getAllProducts() {
        return new ResponseEntity<>(
                new Response(true, "Thành công", productService.findAll()),
                HttpStatus.OK



        );
    }

    // ================================
    // 2) GET PRODUCT BY ID
    // ================================
    @PostMapping("/getProduct")
    public ResponseEntity<Response> getProduct(@Validated @RequestParam("id") Long id) {

        Optional<Product2> product = productService.findById(id);

        if (product.isPresent()) {
            return new ResponseEntity<>(new Response(true, "Thành công", product.get()), HttpStatus.OK);
        }

        return new ResponseEntity<>(new Response(false, "Không tìm thấy sản phẩm", null), HttpStatus.NOT_FOUND);
    }

    // ================================
    // 3) ADD PRODUCT
    // ================================
    @PostMapping("/addProduct")
    public ResponseEntity<?> addProduct(
            @Validated @RequestParam("productName") String productName,
            @Validated @RequestParam("quantity") int quantity,
            @Validated @RequestParam("unitPrice") double unitPrice,
            @Validated @RequestParam("discount") double discount,
            @Validated @RequestParam("status") short status,
            @Validated @RequestParam("description") String description,
            @Validated @RequestParam("categoryId") Long categoryId,
            @RequestParam("images") MultipartFile images
    ) {

        // Check category tồn tại
        Optional<Category2> category = categoryService.findById(categoryId);
        if (category.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Category không tồn tại", null), HttpStatus.BAD_REQUEST);
        }

        Product2 product = new Product2();

        // Upload file
        if (!images.isEmpty()) {
            UUID uuid = UUID.randomUUID();
            String uuidStr = uuid.toString();
            product.setImages(storageService.getSorageFilename(images, uuidStr));
            storageService.store(images, product.getImages());
        }

        product.setProductName(productName);
        product.setQuantity(quantity);
        product.setUnitPrice(unitPrice);
        product.setDiscount(discount);
        product.setStatus(status);
        product.setDescription(description);
        product.setCreateDate(new Date());
        product.setCategory(category.get());

        productService.save(product);

        return new ResponseEntity<>(new Response(true, "Thêm sản phẩm thành công", product), HttpStatus.OK);
    }

    // ================================
    // 4) UPDATE PRODUCT
    // ================================
    @PutMapping("/updateProduct")
    public ResponseEntity<Response> updateProduct(
            @Validated @RequestParam("productId") Long productId,
            @Validated @RequestParam("productName") String productName,
            @Validated @RequestParam("quantity") int quantity,
            @Validated @RequestParam("unitPrice") double unitPrice,
            @Validated @RequestParam("discount") double discount,
            @Validated @RequestParam("status") short status,
            @Validated @RequestParam("description") String description,
            @Validated @RequestParam("categoryId") Long categoryId,
            @RequestParam("images") MultipartFile images
    ) {

        Optional<Product2> optProduct = productService.findById(productId);
        if (optProduct.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Product", null), HttpStatus.BAD_REQUEST);
        }

        Optional<Category2> category = categoryService.findById(categoryId);
        if (category.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Category không tồn tại", null), HttpStatus.BAD_REQUEST);
        }

        Product2 product = optProduct.get();

        if (!images.isEmpty()) {
            UUID uuid = UUID.randomUUID();
            String uuidStr = uuid.toString();
            product.setImages(storageService.getSorageFilename(images, uuidStr));
            storageService.store(images, product.getImages());
        }

        product.setProductName(productName);
        product.setQuantity(quantity);
        product.setUnitPrice(unitPrice);
        product.setDiscount(discount);
        product.setStatus(status);
        product.setDescription(description);
        product.setCategory(category.get());

        productService.save(product);

        return new ResponseEntity<>(new Response(true, "Cập nhật thành công", product), HttpStatus.OK);
    }

    // ================================
    // 5) DELETE PRODUCT
    // ================================
    @DeleteMapping("/deleteProduct")
    public ResponseEntity<Response> deleteProduct(@Validated @RequestParam("productId") Long productId) {

        Optional<Product2> optProduct = productService.findById(productId);

        if (optProduct.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Product", null), HttpStatus.BAD_REQUEST);
        }

        productService.delete(optProduct.get());

        return new ResponseEntity<>(new Response(true, "Xóa thành công", optProduct.get()), HttpStatus.OK);
    }
    @GetMapping("/search")
    public ResponseEntity<Response> searchProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String keyword
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product2> result = productService.findByProductNameContaining(keyword, pageable);

        return new ResponseEntity<>(
                new Response(true, "Thành công", result),
                HttpStatus.OK
        );
    }
}
