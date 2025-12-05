package com.baitap6.controller;

import com.baitap6.entity.Category2;
import com.baitap6.model.Response;
import com.baitap6.services.ICategoryService2;
import com.baitap6.services.IStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/category2")
public class CategoryAPIController2 {
    @Autowired
    private ICategoryService2 categoryService;

    @Autowired
    IStorageService storageService;

    @GetMapping
    public ResponseEntity<Response> getAllCategory() {
        //return ResponseEntity.ok().body(categoryService.findAll());
        return new ResponseEntity<>(new Response(true, "Thành công",
                categoryService.findAll()), HttpStatus.OK);
    }
    @PostMapping(path = "/getCategory")
    public ResponseEntity<Response> getCategory(@Validated @RequestParam("id") Long id) {
        Optional<Category2> category = categoryService.findById(id);
        if (category.isPresent()) {
            //return ResponseEntity.ok().body(category.get());
            return new ResponseEntity<>(new Response(true, "Thành công", category.get()), HttpStatus.OK);
        } else {
            //return ResponseEntity.notFound().build();
            return new ResponseEntity<>(new Response(false, "Thất bại", null), HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping(path = "/addCategory")
    public ResponseEntity<?> addCategory(@Validated @RequestParam("categoryName") String categoryName,
                                         @Validated @RequestParam("icon") MultipartFile icon) {
        Optional<Category2> optCategory = categoryService.findByCategoryName(categoryName);
        if (optCategory.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Category đã tồn tại trong hệ thống");
            //return new ResponseEntity(new Response(false, "Loại sản phẩm này đã tồn tại trong hệ thống", optCategory.get()), HttpStatus.BAD_REQUEST);
        } else {
            Category2 category = new Category2();
            //kiểm tra tồn tại file, lưu file
            if(!icon.isEmpty()) {
                UUID uuid = UUID.randomUUID();
                String uuString = uuid.toString();
                //lưu file vào trường Images
                category.setIcon(storageService.getSorageFilename(icon, uuString));
                storageService.store(icon, category.getIcon());
            }
            category.setCategoryName(categoryName);
            categoryService.save(category);
            //return ResponseEntity.ok().body(category);
            return new ResponseEntity<>(new Response(true, "Thêm Thành công", category), HttpStatus.OK);
        }
    }
    @PutMapping(path = "/updateCategory")
    public ResponseEntity<Response> updateCategory(@Validated @RequestParam("categoryId") Long categoryId,
                                                   @Validated @RequestParam("categoryName") String categoryName,
                                                   @Validated @RequestParam("icon") MultipartFile icon) {
        Optional<Category2> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category", null), HttpStatus.BAD_REQUEST);
        } else if(optCategory.isPresent()) {
            //kiểm tra tồn tại file, lưu file
            if(!icon.isEmpty()) {
                UUID uuid = UUID.randomUUID();
                String uuString = uuid.toString();
                //lưu file vào trường Images
                optCategory.get().setIcon(storageService.getSorageFilename(icon, uuString));
                storageService.store(icon, optCategory.get().getIcon());
            }
            optCategory.get().setCategoryName(categoryName);
            categoryService.save(optCategory.get());
            //return ResponseEntity.ok().body(category);
            return new ResponseEntity<>(new Response(true, "Cập nhật Thành công", optCategory.get()), HttpStatus.OK);
        }
        return null; // Should not reach here, but returning null to satisfy non-void return type.
    }
    @DeleteMapping(path = "/deleteCategory")
    public ResponseEntity<Response> deleteCategory(@Validated @RequestParam("categoryId") Long categoryId){
        Optional<Category2> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category", null), HttpStatus.BAD_REQUEST);
        } else if(optCategory.isPresent()) {
            categoryService.delete(optCategory.get());
            //return ResponseEntity.ok().body(category);
            return new ResponseEntity<>(new Response(true, "Xóa Thành công", optCategory.get()), HttpStatus.OK);
        }
        return null; // Should not reach here, but returning null to satisfy non-void return type.
    }
}
