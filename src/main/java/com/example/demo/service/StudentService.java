package com.example.demo.service;

import com.example.demo.entity.Student;

import java.util.List;

public interface StudentService {
    Student save(Student student);
    Student update(Long id, Student student);
    void deleteById(Long id);
    Student getById(Long id);
    List<Student> getAll();
}

