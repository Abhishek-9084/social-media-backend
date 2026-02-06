package com.portfolio.service;

import com.portfolio.model.Experience;
import com.portfolio.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository repository;

    public List<Experience> getAllExperience() {
        return repository.findAll();
    }

    public void addExperience(Experience exp) {
        repository.save(exp);
    }

    public void deleteExperience(int id) {
        repository.deleteById(id);
    }
}
