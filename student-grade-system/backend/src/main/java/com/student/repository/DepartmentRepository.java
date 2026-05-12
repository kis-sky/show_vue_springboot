package com.student.repository;

import com.student.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findByEnabledTrue();
    Department findByCode(String code);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.department.id = :departmentId")
    long countStudentsByDepartmentId(@Param("departmentId") Long departmentId);
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.department.id = :departmentId")
    long countCoursesByDepartmentId(@Param("departmentId") Long departmentId);
}