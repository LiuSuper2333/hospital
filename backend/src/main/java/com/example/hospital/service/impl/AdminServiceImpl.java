package com.example.hospital.service.impl;

import com.example.hospital.entity.Admin;
import com.example.hospital.mapper.AdminMapper;
import com.example.hospital.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin login(String username, String password) {
        Admin admin = adminMapper.findByUsername(username);
        if (admin != null && admin.getPassword().equals(DigestUtils.md5DigestAsHex(password.getBytes()))) {
            return admin;
        }
        return null;
    }

    @Override
    public Admin findById(Long id) {
        return adminMapper.findById(id);
    }

    @Override
    public Admin findByUsername(String username) {
        return adminMapper.findByUsername(username);
    }

    @Override
    public Admin update(Admin admin) {
        adminMapper.update(admin);
        return adminMapper.findById(admin.getId());
    }

    @Override
    public void delete(Long id) {
        adminMapper.deleteById(id);
    }

    @Override
    public List<Admin> findAll() {
        return adminMapper.findAll();
    }
}