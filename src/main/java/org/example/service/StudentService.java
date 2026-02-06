package org.example.service;

import org.example.entity.Student;
import org.example.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll(String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q);
    }

    public Student getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
