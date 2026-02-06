package com.portfolio.repository;


import java.util.List;


import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.portfolio.exception.ResourceNotFoundException;


import com.portfolio.model.Skill;

@Repository
public class SkillRepository {

    private final JdbcTemplate jdbcTemplate;

    public SkillRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // READ
    public List<Skill> getAllSkills() {
        return jdbcTemplate.query(
            "SELECT * FROM skills",
            new BeanPropertyRowMapper<>(Skill.class)
        );
    }

    // CREATE
    public int addSkill(Skill skill) {
        return jdbcTemplate.update(
            "INSERT INTO skills (name, level) VALUES (?,?)",
            skill.getName(),
            skill.getLevel()
        );
    }

    // UPDATE
    public int updateSkill(int id, Skill skill) {
        return jdbcTemplate.update(
            "UPDATE skills SET name=?, level=? WHERE id=?",
            skill.getName(),
            skill.getLevel(),
            id
        );
    }

    // DELETE
    public int deleteSkill(int id) {
        int rows = jdbcTemplate.update(
            "DELETE FROM skills WHERE id = ?", id
        );

        if (rows == 0) {
            throw new ResourceNotFoundException("Skill not found with id: " + id);
        }

        return rows;
    }

}

