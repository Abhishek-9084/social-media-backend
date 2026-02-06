package com.portfolio.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.portfolio.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")

public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> data) {

        String username = data.get("username");
        String password = data.get("password");

        boolean success = service.login(username, password);

        return success ? "LOGIN_SUCCESS" : "LOGIN_FAILED";
    }
}
