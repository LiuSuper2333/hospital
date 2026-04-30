package com.example.hospital.service;

import com.example.hospital.entity.Admin;

import java.util.List;

public interface AdminService {
    Admin login(String username, String password);
    Admin findById(Long id);
    Admin findByUsername(String username);
    Admin update(Admin admin);
    void delete(Long id);
    List<Admin> findAll();
}