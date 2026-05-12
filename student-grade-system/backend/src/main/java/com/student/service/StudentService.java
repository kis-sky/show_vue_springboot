package com.student.service;

import com.student.entity.Student;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }
    
    public Student getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }
    
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
    
    public Student updateStudent(Long id, Student student) {
        Student existingStudent = studentRepository.findById(id).orElse(null);
        if (existingStudent != null) {
            existingStudent.setStudentId(student.getStudentId());
            existingStudent.setName(student.getName());
            existingStudent.setGender(student.getGender());
            existingStudent.setBirthDate(student.getBirthDate());
            existingStudent.setPhone(student.getPhone());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setDepartment(student.getDepartment());
            existingStudent.setMajor(student.getMajor());
            existingStudent.setClassNumber(student.getClassNumber());
            existingStudent.setAdmissionYear(student.getAdmissionYear());
            existingStudent.setEnabled(student.isEnabled());
            return studentRepository.save(existingStudent);
        }
        return null;
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    
    public List<Student> getStudentsByDepartment(Long departmentId) {
        return studentRepository.findByDepartmentId(departmentId);
    }
    
    public List<Student> getStudentsByClass(String classNumber) {
        return studentRepository.findByClassNumber(classNumber);
    }
    
    public List<Student> searchStudents(String keyword) {
        return studentRepository.searchByKeyword(keyword);
    }
}