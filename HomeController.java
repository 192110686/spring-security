package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AppUser;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/api")
public class HomeController{
    @Autowired
    private UserRepository repo;
    @Autowired
    private PasswordEncoder encoder;
    @GetMapping("/")
    public String messageAuthenticated(){
        return "Welcome";
    }
    @GetMapping("/admin")
    public String message(){
        return "Welcome Admin";
    }
    @PostMapping("/signup")
        public AppUser signup(@RequestBody AppUser user){
            user.setPassword(encoder.encode(user.getPassword()));
            return repo.save(user);
        }
    }
