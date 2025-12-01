package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "lessons")
@Data
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lesson_gen")
    @SequenceGenerator(name="lesson_gen", sequenceName="lesson_seq", allocationSize=1)
    private Long id;
    private String title;

    @ManyToOne
    @JoinColumn(name="course_id")
    private Course course;
}
//import jakarta.persistence.*;
//import lombok.Data;
//
//@Entity
//@Table(name = "lessons")
//@Data
//public class Lesson {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lesson_gen")
//    @SequenceGenerator(name = "lesson_gen", sequenceName = "lesson_seq", allocationSize = 1)
//    private Long id;
//
//    private String title;
//    private String description;
//
//    @ManyToOne
//    @JoinColumn(name = "course_id")
//    private Course course;
//}