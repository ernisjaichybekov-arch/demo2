package com.example.demo.controller;

import com.example.demo.entity.Instructor;
import com.example.demo.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("allInstructors", instructorService.getAll());
        return "instructors";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("instructor", new Instructor());
        return "instructor_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Instructor instructor) {
        instructorService.save(instructor);
        return "redirect:/instructors";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        instructorService.deleteById(id);
        return "redirect:/instructors";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("instructor", instructorService.getById(id));
        return "instructor_form";
    }
}