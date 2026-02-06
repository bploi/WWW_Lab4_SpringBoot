package org.example.service;

import org.example.entity.Subject;
import org.example.repo.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository repo;

    public SubjectService(SubjectRepository repo) {
        this.repo = repo;
    }

    public List<Subject> getAll(String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase(q, q);
    }

    public Subject getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found: " + id));
    }

    public Subject save(Subject s) {
        return repo.save(s);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
