package com.example.demo.entity;




import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "instructors")
@Data
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "instructor_gen")
    @SequenceGenerator(name="instructor_gen", sequenceName="instructor_seq", allocationSize=1)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String photo;

    @OneToMany(mappedBy="instructor", cascade = CascadeType.ALL)
    private List<Course> courses;
}
//import jakarta.persistence.*;
//import lombok.Data;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "instructors")
//@Data
//public class Instructor {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "instructor_gen")
//    @SequenceGenerator(name = "instructor_gen", sequenceName = "instructor_seq", allocationSize = 1)
//    private Long id;
//
//    private String FirstName;
//    private String LastName;
//    private String Email;
//    private String phone;
//
//    @OneToMany(mappedBy = "instructor", cascade = CascadeType.ALL)
//    private List<Course> courses = new ArrayList<>();
//}