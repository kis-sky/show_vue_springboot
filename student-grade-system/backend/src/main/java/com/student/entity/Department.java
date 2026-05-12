package com.student.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String code;
    private String description;
    
    private boolean enabled;
    
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Student> students;
    
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Course> courses;
    
    @Transient
    private int studentCount;
    
    @Transient
    private int courseCount;
    
    public int getStudentCount() {
        return students != null ? students.size() : 0;
    }
    
    public int getCourseCount() {
        return courses != null ? courses.size() : 0;
    }
}