package com.example.demo.service;
import java.util.*;
import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private List<Product> products = new ArrayList<>();
    public List<Product> getAll(){ return products; }
    public Product add(Product p){ products.add(p); return p; }
}
