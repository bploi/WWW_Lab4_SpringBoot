package org.example.service;

import org.example.entity.Enrollment;
import org.example.entity.EnrollmentId;
import org.example.entity.Student;
import org.example.entity.Subject;
import org.example.repo.EnrollmentRepository;
import org.example.repo.StudentRepository;
import org.example.repo.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollRepo;
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;

    public EnrollmentService(EnrollmentRepository enrollRepo,
                             StudentRepository studentRepo,
                             SubjectRepository subjectRepo) {
        this.enrollRepo = enrollRepo;
        this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo;
    }

    public List<Enrollment> listByStudent(Integer studentId) {
        return enrollRepo.findByStudent_Id(studentId);
    }

    public void enroll(Integer studentId, Integer subjectId) {
        Student st = studentRepo.findById(studentId).orElseThrow();
        Subject sb = subjectRepo.findById(subjectId).orElseThrow();

        EnrollmentId id = new EnrollmentId(studentId, subjectId);
        if (enrollRepo.existsById(id)) return; // tránh trùng

        enrollRepo.save(new Enrollment(st, sb));
    }

    public void unenroll(Integer studentId, Integer subjectId) {
        enrollRepo.deleteById(new EnrollmentId(studentId, subjectId));
    }
}
