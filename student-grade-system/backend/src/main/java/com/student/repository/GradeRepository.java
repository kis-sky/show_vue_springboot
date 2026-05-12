package com.student.repository;

import com.student.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course")
    List<Grade> findAll();
    
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course WHERE g.student.id = :studentId")
    List<Grade> findByStudentId(@Param("studentId") Long studentId);
    
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course WHERE g.course.id = :courseId")
    List<Grade> findByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course WHERE g.semester = :semester")
    List<Grade> findBySemester(@Param("semester") String semester);
    
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course WHERE g.year = :year")
    List<Grade> findByYear(@Param("year") String year);
    
    @Query("SELECT g FROM Grade g LEFT JOIN FETCH g.student LEFT JOIN FETCH g.course WHERE g.student.id = :studentId AND g.course.id = :courseId")
    Grade findByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
    
    @Query("SELECT AVG(g.score) FROM Grade g WHERE g.student.id = :studentId")
    Double findAverageScoreByStudentId(@Param("studentId") Long studentId);
}