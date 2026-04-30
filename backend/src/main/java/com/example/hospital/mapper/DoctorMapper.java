package com.example.hospital.mapper;

import com.example.hospital.entity.Doctor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DoctorMapper {
    Doctor findByUsername(@Param("username") String username);
    Doctor findById(@Param("id") Long id);
    int insert(Doctor doctor);
    int update(Doctor doctor);
    int deleteById(@Param("id") Long id);
    List<Doctor> findAll();
    List<Doctor> findByDepartmentId(@Param("departmentId") Long departmentId);
    int count();
}