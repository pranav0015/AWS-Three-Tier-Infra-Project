package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.service.UserService;
import com.example.demo.model.User;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "AWS 3-Tier App Running 🚀";
    }

    @GetMapping("/health")
    public String health() {
        return "This is health check";
    }
}