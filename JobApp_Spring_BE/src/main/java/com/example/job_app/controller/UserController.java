package com.example.job_app.controller;

import com.example.job_app.model.User;
import com.example.job_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return service.saveUser(user);
    }
}
