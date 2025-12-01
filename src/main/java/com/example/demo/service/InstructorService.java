package com.example.demo.service;


import com.example.demo.entity.Instructor;

import java.util.List;

public interface InstructorService {
    Instructor save(Instructor instructor);
    Instructor update(Long id, Instructor instructor);
    void deleteById(Long id);
    Instructor getById(Long id);
    List<Instructor> getAll();
}