package com.student.controller;

import com.student.entity.Grade;
import com.student.service.GradeService;
import com.student.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grades")
public class GradeController {
    @Autowired
    private GradeService gradeService;
    
    @Autowired
    private ActivityService activityService;
    
    @GetMapping
    public ResponseEntity<List<Grade>> getAllGrades() {
        try {
            List<Grade> grades = gradeService.getAllGrades();
            System.out.println("获取成绩列表成功，数量：" + grades.size());
            return ResponseEntity.ok(grades);
        } catch (Exception e) {
            System.out.println("获取成绩列表失败：" + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Grade> getGradeById(@PathVariable Long id) {
        Grade grade = gradeService.getGradeById(id);
        return grade != null ? ResponseEntity.ok(grade) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Grade>> getGradesByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGradesByStudent(studentId));
    }
    
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Grade>> getGradesByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(gradeService.getGradesByCourse(courseId));
    }
    
    @PostMapping
    public ResponseEntity<Grade> createGrade(@RequestBody Grade grade) {
        Grade createdGrade = gradeService.createGrade(grade);
        activityService.addActivity("add_grade", "新增成绩：" + createdGrade.getStudent().getName() + " - " + createdGrade.getCourse().getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdGrade);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Grade> updateGrade(@PathVariable Long id, @RequestBody Grade grade) {
        Grade updatedGrade = gradeService.updateGrade(id, grade);
        if (updatedGrade != null) {
            activityService.addActivity("update_grade", "更新成绩：" + updatedGrade.getStudent().getName() + " - " + updatedGrade.getCourse().getName());
        }
        return updatedGrade != null ? ResponseEntity.ok(updatedGrade) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(@PathVariable Long id) {
        Grade grade = gradeService.getGradeById(id);
        if (grade != null) {
            activityService.addActivity("delete_grade", "删除成绩：" + grade.getStudent().getName() + " - " + grade.getCourse().getName());
        }
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/student-course/{studentId}/{courseId}")
    public ResponseEntity<Grade> getGradeByStudentAndCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        Grade grade = gradeService.getGradeByStudentAndCourse(studentId, courseId);
        return grade != null ? ResponseEntity.ok(grade) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/average/{studentId}")
    public ResponseEntity<Double> getAverageScoreByStudent(@PathVariable Long studentId) {
        Double averageScore = gradeService.getAverageScoreByStudent(studentId);
        return ResponseEntity.ok(averageScore);
    }
    
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<Grade>> getGradesBySemester(@PathVariable String semester) {
        return ResponseEntity.ok(gradeService.getGradesBySemester(semester));
    }
    
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Grade>> getGradesByYear(@PathVariable String year) {
        return ResponseEntity.ok(gradeService.getGradesByYear(year));
    }
}