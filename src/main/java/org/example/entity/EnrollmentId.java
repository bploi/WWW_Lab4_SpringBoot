package org.example.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class EnrollmentId implements Serializable {
    private Integer studentId;
    private Integer subjectId;

    public EnrollmentId() {}
    public EnrollmentId(Integer studentId, Integer subjectId) {
        this.studentId = studentId; this.subjectId = subjectId;
    }

    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }
    public Integer getSubjectId() { return subjectId; }
    public void setSubjectId(Integer subjectId) { this.subjectId = subjectId; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EnrollmentId that)) return false;
        return Objects.equals(studentId, that.studentId) && Objects.equals(subjectId, that.subjectId);
    }
    @Override public int hashCode() { return Objects.hash(studentId, subjectId); }
}
