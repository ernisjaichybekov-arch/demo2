package com.example.demo.service;

import com.example.demo.entity.Lesson;

import java.util.List;

public interface LessonService {
    Lesson save(Long courseId, Lesson lesson);
    Lesson update(Long id, Lesson lesson);
    void deleteById(Long id);
    Lesson getById(Long id);
    List<Lesson> getAll();
    List<Lesson> getAllByCourseId(Long courseId);
}