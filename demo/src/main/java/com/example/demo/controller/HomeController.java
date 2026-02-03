package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String index() {
        return "index";
    }

    @GetMapping("/demo")
    public String demopage(Model model) {
        Student student = new Student(1, "Nguyễn Văn A");
        model.addAttribute("student",student);
        model.addAttribute("message","Welcome Thymeleaf!");
        return "demo";
    }
}