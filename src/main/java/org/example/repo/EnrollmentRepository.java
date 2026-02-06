package org.example.repo;

import org.example.entity.Enrollment;
import org.example.entity.EnrollmentId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, EnrollmentId> {
    List<Enrollment> findByStudent_Id(Integer studentId);
}
