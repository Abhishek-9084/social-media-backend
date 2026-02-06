package com.portfolio.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.portfolio.model.Skill;
import com.portfolio.repository.SkillRepository;

@Service
public class SkillService {

    private final SkillRepository repo;

    public SkillService(SkillRepository repo) {
        this.repo = repo;
    }

    public List<Skill> getSkills() {
        return repo.getAllSkills();
    }

    public void addSkill(Skill skill) {
        repo.addSkill(skill);
    }

    public void updateSkill(int id, Skill skill) {
        repo.updateSkill(id, skill);
    }

    public void deleteSkill(int id) {
        repo.deleteSkill(id);
    }
}
