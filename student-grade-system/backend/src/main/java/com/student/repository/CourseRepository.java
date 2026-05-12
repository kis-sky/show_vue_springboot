package com.student.repository;

import com.student.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Course findByCourseId(String courseId);
    List<Course> findByDepartmentId(Long departmentId);
    List<Course> findBySemester(String semester);
    List<Course> findByType(String type);
}