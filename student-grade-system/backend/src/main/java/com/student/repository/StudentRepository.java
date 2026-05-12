package com.student.repository;

import com.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findByStudentId(String studentId);
    List<Student> findByDepartmentId(Long departmentId);
    List<Student> findByClassNumber(String classNumber);
    List<Student> findByAdmissionYear(String admissionYear);
    
    @Query("SELECT s FROM Student s WHERE s.name LIKE %:keyword% OR s.studentId LIKE %:keyword%")
    List<Student> searchByKeyword(@Param("keyword") String keyword);
}