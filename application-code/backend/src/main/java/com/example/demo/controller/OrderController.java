package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.service.OrderService;
import com.example.demo.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService s){ this.service = s; }

    @GetMapping public List<Order> get(){ return service.getAll(); }
    @PostMapping public Order add(@RequestBody Order o){ return service.add(o); }
}
