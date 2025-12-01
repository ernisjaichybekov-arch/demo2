package com.example.demo.service.impl;



import com.example.demo.Repository.InstructorRepository;
import com.example.demo.entity.Instructor;
import com.example.demo.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Override
    public Instructor save(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor update(Long id, Instructor instructor) {
        Instructor inst = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
        inst.setFirstName(instructor.getFirstName());
        inst.setLastName(instructor.getLastName());
        inst.setEmail(instructor.getEmail());
        inst.setPhoneNumber(instructor.getPhoneNumber());
        inst.setPhoto(instructor.getPhoto());
        return instructorRepository.save(inst);
    }

    @Override
    public void deleteById(Long id) {
        instructorRepository.deleteById(id);
    }

    @Override
    public Instructor getById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
    }

    @Override
    public List<Instructor> getAll() {
        return instructorRepository.findAll();
}
}