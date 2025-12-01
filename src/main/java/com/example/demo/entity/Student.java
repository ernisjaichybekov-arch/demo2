package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "students")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_gen")
    @SequenceGenerator(name="student_gen", sequenceName="student_seq", allocationSize=1)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String photo;

    @ManyToMany(mappedBy="students")
    private List<Course> courses;
}
//import jakarta.persistence.*;
//import lombok.Data;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "students")
//@Data
//public class Student {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_gen")
//    @SequenceGenerator(name = "student_gen", sequenceName = "student_seq", allocationSize = 1)
//    private Long id;
//
//    private String firstName;
//    private String lastName;
//    private int age;
//
//    @ManyToMany(mappedBy = "students")
//    private List<Course> courses = new ArrayList<>();
//}