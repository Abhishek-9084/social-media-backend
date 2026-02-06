package com.portfolio.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.portfolio.model.Project;
import com.portfolio.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository repo;

    public ProjectService(ProjectRepository repo) {
        this.repo = repo;
    }

    public List<Project> getProjects() {
        return repo.getAllProjects();
    }

    public void addProject(Project p) {
        repo.addProject(p);
    }
    public void deleteProject(int id) {
        repo.deleteProject(id);
    }
    public void updateProject(
            int id,
            String title,
            String description,
            String githubLink,
            MultipartFile image
    ) {
        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            // reuse your existing image upload logic
            imagePath = image.getOriginalFilename(); // or saved filename
        }

        repo.updateProject(id, title, description, githubLink, imagePath);
    }
}
