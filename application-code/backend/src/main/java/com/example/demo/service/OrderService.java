package com.example.demo.service;
import java.util.*;
import com.example.demo.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private List<Order> orders = new ArrayList<>();
    public List<Order> getAll(){ return orders; }
    public Order add(Order o){ orders.add(o); return o; }
}
