package com.student.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String courseId;
    private String name;
    private String description;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    
    private Integer credit;
    private Integer hours;
    private String type;
    private String semester;
    
    private boolean enabled;
}