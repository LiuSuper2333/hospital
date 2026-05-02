package com.example.hospital.service;

import com.example.hospital.dto.RegisterRequest;
import com.example.hospital.entity.User;

import java.util.List;

public interface UserService {
    User login(String username, String password);
    User register(RegisterRequest request);
    User findById(Long id);
    User findByUsername(String username);
    User update(User user);
    void delete(Long id);
    List<User> findAll();
    long count();
    long countByRole(Integer role);
}