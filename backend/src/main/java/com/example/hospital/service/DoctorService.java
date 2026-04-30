package com.example.hospital.service;

import com.example.hospital.entity.Doctor;

import java.util.List;

public interface DoctorService {
    Doctor login(String username, String password);
    Doctor findById(Long id);
    Doctor findByUsername(String username);
    Doctor save(Doctor doctor);
    Doctor update(Doctor doctor);
    void delete(Long id);
    List<Doctor> findAll();
    List<Doctor> findByDepartmentId(Long departmentId);
    long count();
}