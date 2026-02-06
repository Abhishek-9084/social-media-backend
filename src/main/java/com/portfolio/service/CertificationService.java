package com.portfolio.service;

import com.portfolio.model.Certification;
import com.portfolio.repository.CertificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CertificationService {

    private final CertificationRepository repository;

    public CertificationService(CertificationRepository repository) {
        this.repository = repository;
    }

    public List<Certification> getAllCertifications() {
        return repository.findAll();
    }

    public void addCertification(Certification cert) {
        repository.save(cert);
    }

    public void deleteCertification(int id) {
        repository.deleteById(id);
    }
}
