package org.example.controller;

import org.example.service.EnrollmentService;
import org.example.service.StudentService;
import org.example.service.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/enroll")
public class EnrollmentController {
    private final EnrollmentService enrollService;
    private final StudentService studentService;
    private final SubjectService subjectService;

    public EnrollmentController(EnrollmentService enrollService,
                                StudentService studentService,
                                SubjectService subjectService) {
        this.enrollService = enrollService;
        this.studentService = studentService;
        this.subjectService = subjectService;
    }

    @GetMapping
    public String form(@RequestParam(value = "studentId", required = false) Integer studentId, Model model) {
        model.addAttribute("students", studentService.getAll(null));
        model.addAttribute("subjects", subjectService.getAll(null));

        if (studentId != null) {
            model.addAttribute("selectedStudent", studentService.getById(studentId));
            model.addAttribute("enrollments", enrollService.listByStudent(studentId));
        }
        return "enroll/form";
    }

    @PostMapping
    public String doEnroll(@RequestParam Integer studentId, @RequestParam Integer subjectId) {
        enrollService.enroll(studentId, subjectId);
        return "redirect:/enroll?studentId=" + studentId;
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Integer studentId, @RequestParam Integer subjectId) {
        enrollService.unenroll(studentId, subjectId);
        return "redirect:/enroll?studentId=" + studentId;
    }
}
