package com.student.service;

import com.student.entity.Grade;
import com.student.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {
    @Autowired
    private GradeRepository gradeRepository;
    
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }
    
    public Grade getGradeById(Long id) {
        return gradeRepository.findById(id).orElse(null);
    }
    
    public List<Grade> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }
    
    public List<Grade> getGradesByCourse(Long courseId) {
        return gradeRepository.findByCourseId(courseId);
    }
    
    public Grade createGrade(Grade grade) {
        // 计算等级
        calculateGradeLevel(grade);
        return gradeRepository.save(grade);
    }
    
    public Grade updateGrade(Long id, Grade grade) {
        Grade existingGrade = gradeRepository.findById(id).orElse(null);
        if (existingGrade != null) {
            existingGrade.setScore(grade.getScore());
            existingGrade.setSemester(grade.getSemester());
            existingGrade.setYear(grade.getYear());
            existingGrade.setStatus(grade.getStatus());
            existingGrade.setRemark(grade.getRemark());
            // 重新计算等级
            calculateGradeLevel(existingGrade);
            return gradeRepository.save(existingGrade);
        }
        return null;
    }
    
    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }
    
    public Grade getGradeByStudentAndCourse(Long studentId, Long courseId) {
        return gradeRepository.findByStudentAndCourse(studentId, courseId);
    }
    
    public Double getAverageScoreByStudent(Long studentId) {
        return gradeRepository.findAverageScoreByStudentId(studentId);
    }
    
    public List<Grade> getGradesBySemester(String semester) {
        return gradeRepository.findBySemester(semester);
    }
    
    public List<Grade> getGradesByYear(String year) {
        return gradeRepository.findByYear(year);
    }
    
    // 计算成绩等级
    private void calculateGradeLevel(Grade grade) {
        Double score = grade.getScore();
        if (score >= 90) {
            grade.setGradeLevel("优秀");
        } else if (score >= 80) {
            grade.setGradeLevel("良好");
        } else if (score >= 70) {
            grade.setGradeLevel("中等");
        } else if (score >= 60) {
            grade.setGradeLevel("及格");
        } else {
            grade.setGradeLevel("不及格");
        }
    }
}