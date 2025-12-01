package com.example.demo.entity;



import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "courses")
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "course_gen")
    @SequenceGenerator(name="course_gen", sequenceName="course_seq", allocationSize=1)
    private Long id;
    private String title;
    private String description;
    private String startDate;

    @ManyToOne
    @JoinColumn(name="instructor_id")
    private Instructor instructor;

    @ManyToMany
    @JoinTable(
            name="course_students",
            joinColumns=@JoinColumn(name="course_id"),
            inverseJoinColumns=@JoinColumn(name="student_id")
    )
    private List<Student> students;

    @OneToMany(mappedBy="course", cascade = CascadeType.ALL)
    private List<Lesson> lessons;
}