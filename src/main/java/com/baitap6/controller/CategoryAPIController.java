package com.baitap6.controller;

import com.baitap6.entity.Category;
import com.baitap6.services.ICategoryService;
import com.baitap6.services.Impl.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/category")
public class CategoryAPIController {
    @Autowired
    private ICategoryService categoryService;

    @RequestMapping("")
    public ResponseEntity<?> list() {
        return new ResponseEntity<>(categoryService.findAll(), HttpStatus.OK);
    }
    @GetMapping("/get")
    public ResponseEntity<List<Category>> getCategory(@RequestParam("name") String categoryname) {
        List<Category> category = categoryService.search(categoryname);

        // Nếu không tìm thấy
        if (category.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body((List<Category>) Map.of("message", "Category not found"));
        }
        // Nếu tìm thấy
        return ResponseEntity.ok(category);
    }
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Category category) {
        return new ResponseEntity<>(categoryService.save(category), HttpStatus.CREATED);
    }
    @RequestMapping(value = "/update/{id}",method = RequestMethod.PUT)
    public ResponseEntity<?> update(@Valid @RequestBody Category category, @PathVariable("id") Integer id) {
        Optional<Category> cate= categoryService.findById(id);
        if (cate.isEmpty()) {
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Category not found"));
        }
        Category existing = cate.get();
        existing.setCategoryName(category.getCategoryName());
        Category updated= categoryService.save(existing);

        return ResponseEntity.ok(updated);

    }
    @DeleteMapping("/contact/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable("id") Integer categoryid) {
        Optional<Category> cate = categoryService.findById(categoryid);

        if (cate.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Category not found"));
        }

        categoryService.deleteById(cate.get().getId());
        return ResponseEntity.noContent().build(); // 204 No Content
    }



}
