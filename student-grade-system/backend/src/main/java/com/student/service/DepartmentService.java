package com.student.service;

import com.student.entity.Department;
import com.student.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;
    
    public List<Department> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        departments.forEach(dept -> {
            dept.getStudentCount();
            dept.getCourseCount();
        });
        return departments;
    }
    
    public List<Department> getEnabledDepartments() {
        List<Department> departments = departmentRepository.findByEnabledTrue();
        departments.forEach(dept -> {
            dept.getStudentCount();
            dept.getCourseCount();
        });
        return departments;
    }
    
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }
    
    public Department getDepartmentByCode(String code) {
        return departmentRepository.findByCode(code);
    }
    
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }
    
    public Department updateDepartment(Long id, Department department) {
        Department existingDepartment = departmentRepository.findById(id).orElse(null);
        if (existingDepartment != null) {
            existingDepartment.setName(department.getName());
            existingDepartment.setCode(department.getCode());
            existingDepartment.setDescription(department.getDescription());
            existingDepartment.setEnabled(department.isEnabled());
            return departmentRepository.save(existingDepartment);
        }
        return null;
    }
    
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }
}