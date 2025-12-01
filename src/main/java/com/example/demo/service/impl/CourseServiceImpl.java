package com.example.demo.service.impl;

import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.InstructorRepository;
import com.example.demo.entity.Course;
import com.example.demo.entity.Instructor;
import com.example.demo.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Override
    public Course save(Course course, Long instructorId) {
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    @Override
    public Course update(Long id, Course course) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setTitle(course.getTitle());
        c.setDescription(course.getDescription());
        c.setStartDate(course.getStartDate());
        return courseRepository.save(c);
    }

    @Override
    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }

    @Override
    public Course getById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public List<Course> getAll() {
        return courseRepository.findAll();
}
}