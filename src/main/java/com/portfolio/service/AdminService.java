package com.portfolio.service;

import org.springframework.stereotype.Service;

import com.portfolio.repository.AdminRepository;

@Service
public class AdminService {

    private final AdminRepository repo;

    public AdminService(AdminRepository repo) {
        this.repo = repo;
    }

    public boolean login(String username, String password) {
        return repo.validateAdmin(username, password);
    }
}
