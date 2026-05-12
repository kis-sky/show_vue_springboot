package com.student.service;

import com.student.entity.Course;
import com.student.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;
    
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }
    
    public Course getCourseByCourseId(String courseId) {
        return courseRepository.findByCourseId(courseId);
    }
    
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }
    
    public Course updateCourse(Long id, Course course) {
        Course existingCourse = courseRepository.findById(id).orElse(null);
        if (existingCourse != null) {
            existingCourse.setCourseId(course.getCourseId());
            existingCourse.setName(course.getName());
            existingCourse.setDescription(course.getDescription());
            existingCourse.setDepartment(course.getDepartment());
            existingCourse.setCredit(course.getCredit());
            existingCourse.setHours(course.getHours());
            existingCourse.setType(course.getType());
            existingCourse.setSemester(course.getSemester());
            existingCourse.setEnabled(course.isEnabled());
            return courseRepository.save(existingCourse);
        }
        return null;
    }
    
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
    
    public List<Course> getCoursesByDepartment(Long departmentId) {
        return courseRepository.findByDepartmentId(departmentId);
    }
    
    public List<Course> getCoursesBySemester(String semester) {
        return courseRepository.findBySemester(semester);
    }
    
    public List<Course> getCoursesByType(String type) {
        return courseRepository.findByType(type);
    }
}