package com.example.demo.service;


import com.example.demo.entity.Course;

import java.util.List;

public interface CourseService {
    Course save(Course course, Long instructorId);
    Course update(Long id, Course course);
    void deleteById(Long id);
    Course getById(Long id);
    List<Course> getAll();
}