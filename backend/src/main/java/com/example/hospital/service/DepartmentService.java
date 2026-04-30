package com.example.hospital.service;

import com.example.hospital.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department findById(Long id);
    Department findByName(String name);
    Department save(Department department);
    Department update(Department department);
    void delete(Long id);
    List<Department> findAll();
    long count();
}