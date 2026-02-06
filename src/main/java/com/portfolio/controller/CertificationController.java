package com.portfolio.controller;

import com.portfolio.model.Certification;
import com.portfolio.service.CertificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certifications")
@CrossOrigin(origins = "http://localhost:3000")
public class CertificationController {

    private final CertificationService service;

    public CertificationController(CertificationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Certification> getAll() {
        return service.getAllCertifications();
    }

    @PostMapping
    public void add(@RequestBody Certification cert) {
        service.addCertification(cert);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteCertification(id);
    }
}
