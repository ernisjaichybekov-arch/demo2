package com.example.demo.controller;


import com.example.demo.entity.Lesson;
import com.example.demo.service.CourseService;
import com.example.demo.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;
    private final CourseService courseService;

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("allLessons", lessonService.getAll());
        return "lessons";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("lesson", new Lesson());
        model.addAttribute("allCourses", courseService.getAll());
        return "lesson_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Lesson lesson, @RequestParam Long courseId) {
        lessonService.save(courseId, lesson);
        return "redirect:/lessons";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        lessonService.deleteById(id);
        return "redirect:/lessons";
    }

    @GetMapping("/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("lesson", lessonService.getById(id));
        model.addAttribute("allCourses", courseService.getAll());
        return "lesson_form";
}
}