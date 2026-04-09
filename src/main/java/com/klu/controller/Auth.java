package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.User;
import com.klu.security.JwtUtil;
import com.klu.dervice.UserService;

@RestController
@CrossOrigin
public class Auth {

    @Autowired
    private UserService service;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User validUser = service.login(user.getUsername(), user.getPassword());

        if (validUser == null) {
            return "Invalid Credentials";
        }

        return jwtUtil.generateToken(validUser.getUsername());
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.saveUser(user);
    }

    @GetMapping("/admin/add")
    public String adminAdd() {
        return "Admin Add Access Granted";
    }

    @GetMapping("/admin/delete")
    public String adminDelete() {
        return "Admin Delete Access Granted";
    }

    @GetMapping("/employee/profile")
    public String employeeProfile() {
        return "Employee Profile Access Granted";
    }
}