package com.portfolio.repository;

import com.portfolio.model.Experience;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ExperienceRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Experience> findAll() {
        String sql = "SELECT * FROM experience ORDER BY id DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Experience exp = new Experience();
            exp.setId(rs.getInt("id"));
            exp.setTitle(rs.getString("title"));
            exp.setCompany(rs.getString("company"));
            exp.setDuration(rs.getString("duration"));
            exp.setDescription(rs.getString("description"));
            return exp;
        });
    }

    public void save(Experience exp) {
        String sql = "INSERT INTO experience (title, company, duration, description) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                exp.getTitle(),
                exp.getCompany(),
                exp.getDuration(),
                exp.getDescription()
        );
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM experience WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
