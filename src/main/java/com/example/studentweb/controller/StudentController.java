package com.example.studentweb.controller;

import com.example.studentweb.dao.StudentRepository;
import com.example.studentweb.entity.Student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Контроллер работы со студентами (веб-формы Thymeleaf).
 */
@Controller
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("students", repository.findAll());
        return "list-students";
    }

    @GetMapping("/addStudentForm")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student-form";
    }

    @PostMapping("/saveStudent")
    public String save(@ModelAttribute("student") Student student) {
        repository.save(student);
        return "redirect:/list";
    }

    @GetMapping("/showUpdateForm")
    public String updateForm(@RequestParam("studentId") Long id, Model model) {
        model.addAttribute("student", repository.findById(id).orElseThrow());
        return "add-student-form";
    }

    @GetMapping("/deleteStudent")
    public String delete(@RequestParam("studentId") Long id) {
        repository.deleteById(id);
        return "redirect:/list";
    }
}
