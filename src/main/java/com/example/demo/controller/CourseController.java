package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import com.example.demo.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final InstructorService instructorService;

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("allCourses", courseService.getAll());
        return "courses";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("allInstructors", instructorService.getAll());
        return "course_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Course course, @RequestParam Long instructorId) {
        courseService.save(course, instructorId);
        return "redirect:/courses";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        courseService.deleteById(id);
        return "redirect:/courses";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        model.addAttribute("allInstructors", instructorService.getAll());
        return "course_form";
}
}