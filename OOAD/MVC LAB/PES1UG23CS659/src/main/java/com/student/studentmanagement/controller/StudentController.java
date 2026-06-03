package com.student.studentmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.StudentRepository;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", repo.findAll());
        return "index";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {

        Student existing = repo.findByEmailAndCourse(student.getEmail(), student.getCourse());

        if(existing != null && !existing.getId().equals(student.getId())) {
            model.addAttribute("error","Student with this email and course already exists!");
            model.addAttribute("students", repo.findAll());
            return "index";  // do not save duplicate
        }

        repo.save(student);
        return "redirect:/";
    }
}