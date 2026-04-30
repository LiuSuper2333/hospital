package com.example.hospital.service.impl;

import com.example.hospital.entity.Department;
import com.example.hospital.mapper.DepartmentMapper;
import com.example.hospital.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public Department findById(Long id) {
        return departmentMapper.findById(id);
    }

    @Override
    public Department findByName(String name) {
        return departmentMapper.findByName(name);
    }

    @Override
    public Department save(Department department) {
        if (departmentMapper.findByName(department.getName()) != null) {
            throw new IllegalArgumentException("科室名称已存在");
        }
        departmentMapper.insert(department);
        return department;
    }

    @Override
    public Department update(Department department) {
        departmentMapper.update(department);
        return departmentMapper.findById(department.getId());
    }

    @Override
    public void delete(Long id) {
        departmentMapper.deleteById(id);
    }

    @Override
    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    @Override
    public long count() {
        return departmentMapper.count();
    }
}