package com.example.hospital.service.impl;

import com.example.hospital.entity.Doctor;
import com.example.hospital.mapper.DoctorMapper;
import com.example.hospital.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Override
    public Doctor login(String username, String password) {
        Doctor doctor = doctorMapper.findByUsername(username);
        if (doctor != null && doctor.getPassword().equals(DigestUtils.md5DigestAsHex(password.getBytes()))) {
            return doctor;
        }
        return null;
    }

    @Override
    public Doctor findById(Long id) {
        return doctorMapper.findById(id);
    }

    @Override
    public Doctor findByUsername(String username) {
        return doctorMapper.findByUsername(username);
    }

    @Override
    public Doctor save(Doctor doctor) {
        if (doctorMapper.findByUsername(doctor.getUsername()) != null) {
            throw new IllegalArgumentException("用户名已存在");
        }
        doctor.setPassword(DigestUtils.md5DigestAsHex(doctor.getPassword().getBytes()));
        doctorMapper.insert(doctor);
        return doctor;
    }

    @Override
    public Doctor update(Doctor doctor) {
        doctorMapper.update(doctor);
        return doctorMapper.findById(doctor.getId());
    }

    @Override
    public void delete(Long id) {
        doctorMapper.deleteById(id);
    }

    @Override
    public List<Doctor> findAll() {
        return doctorMapper.findAll();
    }

    @Override
    public List<Doctor> findByDepartmentId(Long departmentId) {
        return doctorMapper.findByDepartmentId(departmentId);
    }

    @Override
    public long count() {
        return doctorMapper.count();
    }
}