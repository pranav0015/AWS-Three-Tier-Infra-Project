package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.service.ProductService;
import com.example.demo.model.Product;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService s){ this.service = s; }

    @GetMapping public List<Product> get(){ return service.getAll(); }
    @PostMapping public Product add(@RequestBody Product p){ return service.add(p); }
}
