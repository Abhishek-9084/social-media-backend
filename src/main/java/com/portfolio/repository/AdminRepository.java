package com.portfolio.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminRepository {

    private final JdbcTemplate jdbcTemplate;

    public AdminRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean validateAdmin(String username, String password) {
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM admin WHERE username=? AND password=?",
            Integer.class,
            username,
            password
        );
        return count != null && count > 0;
    }
}

