package com.portfolio.repository;

import org.springframework.stereotype.Repository;
import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.portfolio.exception.ResourceNotFoundException;
import com.portfolio.model.Project;

@Repository
public class ProjectRepository {
	
	private final JdbcTemplate jdbcTemplate;

    public ProjectRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Project> getAllProjects() {
        return jdbcTemplate.query(
            "SELECT * FROM projects",
            new BeanPropertyRowMapper<>(Project.class)
        );
    }

    public int addProject(Project p) {
        return jdbcTemplate.update(
            "INSERT INTO projects (title, description, github_link, image_path) VALUES (?,?,?,?)",
            p.getTitle(),
            p.getDescription(),
            p.getGithubLink(),
            p.getImagePath()
        );
    }

    
    public int deleteProject(int id) {
        int rows = jdbcTemplate.update(
            "DELETE FROM projects WHERE id = ?", id
        );

        if (rows == 0) {
            throw new ResourceNotFoundException("Project not found with id: " + id);
        }

        return rows;
    }
    public int updateProject(
            int id,
            String title,
            String description,
            String githubLink,
            String imagePath
    ) {
        String sql;

        if (imagePath != null) {
            sql = "UPDATE projects SET title=?, description=?, github_link=?, image_path=? WHERE id=?";
            return jdbcTemplate.update(sql, title, description, githubLink, imagePath, id);
        } else {
            sql = "UPDATE projects SET title=?, description=?, github_link=? WHERE id=?";
            return jdbcTemplate.update(sql, title, description, githubLink, id);
        }
    }



}
