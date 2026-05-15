package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.demo.service.UserService;
import com.example.demo.model.User;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService s){ this.service = s; }

    @GetMapping public List<User> get(){ return service.getAll(); }
    @PostMapping public User add(@RequestBody User u){ return service.add(u); }
}
