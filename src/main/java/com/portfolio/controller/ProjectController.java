package com.portfolio.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.portfolio.model.Project;
import com.portfolio.service.ProjectService;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.io.IOException;


@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:3000")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    public List<Project> getAll() {
        return service.getProjects();
    }

    @PostMapping(consumes = "multipart/form-data")
    public String addProject(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("githubLink") String githubLink,
            @RequestParam("image") MultipartFile image
    ) throws IOException {

        String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Files.copy(image.getInputStream(), uploadPath.resolve(fileName));

        Project p = new Project();
        p.setTitle(title);
        p.setDescription(description);
        p.setGithubLink(githubLink);
        p.setImagePath(fileName);

        service.addProject(p);
        return "Project added with image";
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable int id) {
        service.deleteProject(id);
        return ResponseEntity.ok().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProject(
            @PathVariable int id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("githubLink") String githubLink,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        service.updateProject(id, title, description, githubLink, image);
        return ResponseEntity.ok().build();
    }

}

