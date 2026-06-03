package com.example.mvc.controller;

import com.example.mvc.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

@GetMapping("/")
public String showForm() {
return "index";
}

@PostMapping("/submit")
public String submitForm(@RequestParam String name, Model model) {
Student student = new Student(name);
model.addAttribute("student", student);
return "result";
}
}