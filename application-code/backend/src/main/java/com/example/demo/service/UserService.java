package com.example.demo.service;
import java.util.*;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private List<User> users = new ArrayList<>();
    public List<User> getAll(){ return users; }
    public User add(User u){ users.add(u); return u; }
}
