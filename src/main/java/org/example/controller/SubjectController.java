package org.example.controller;

import jakarta.validation.Valid;
import org.example.entity.Subject;
import org.example.service.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {
    private final SubjectService service;

    public SubjectController(SubjectService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("q", q);
        model.addAttribute("subjects", service.getAll(q));
        return "subjects/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subjects/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("subject") Subject subject, BindingResult br) {
        if (br.hasErrors()) return "subjects/form";
        service.save(subject);
        return "redirect:/subjects";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("subject", service.getById(id));
        return "subjects/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/subjects";
    }
}
