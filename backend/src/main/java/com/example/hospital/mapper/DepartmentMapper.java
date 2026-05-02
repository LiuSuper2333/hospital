package com.example.hospital.mapper;

import com.example.hospital.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface DepartmentMapper {
    Department findById(@Param("id") Long id);
    Department findByName(@Param("name") String name);
    int insert(Department department);
    int update(Department department);
    int deleteById(@Param("id") Long id);
    List<Department> findAll();
    int count();
    List<Map<String, Object>> countByDepartment();
}