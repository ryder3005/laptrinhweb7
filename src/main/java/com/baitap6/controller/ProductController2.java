package com.baitap6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/products")
public class ProductController2 {
    @GetMapping
    public String list() {
        return "admin/product/list";
    }
}
