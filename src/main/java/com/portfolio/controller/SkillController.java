package com.portfolio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.portfolio.model.Skill;
import com.portfolio.service.SkillService;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "http://localhost:3000")
public class SkillController {

    private final SkillService service;

    public SkillController(SkillService service) {
        this.service = service;
    }

    // READ
    @GetMapping
    public List<Skill> getAllSkills() {
        return service.getSkills();
    }

    // CREATE
    @PostMapping
    public String addSkill(@RequestBody Skill skill) {
        service.addSkill(skill);
        return "Skill added successfully";
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateSkill(@PathVariable int id, @RequestBody Skill skill) {
        service.updateSkill(id, skill);
        return "Skill updated successfully";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable int id) {
        service.deleteSkill(id);
        return "Skill deleted successfully";
    }
}
