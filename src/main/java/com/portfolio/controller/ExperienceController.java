package com.portfolio.controller;

import com.portfolio.model.Experience;
import com.portfolio.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
@CrossOrigin(origins = "http://localhost:3000")
public class ExperienceController {

    @Autowired
    private ExperienceService service;

    @GetMapping
    public List<Experience> getAllExperience() {
        return service.getAllExperience();
    }

    @PostMapping
    public ResponseEntity<?> addExperience(@RequestBody Experience exp) {
        service.addExperience(exp);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExperience(@PathVariable int id) {
        service.deleteExperience(id);
        return ResponseEntity.ok().build();
    }
}
