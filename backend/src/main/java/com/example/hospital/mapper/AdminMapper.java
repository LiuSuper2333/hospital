package com.example.hospital.mapper;

import com.example.hospital.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminMapper {
    Admin findByUsername(@Param("username") String username);
    Admin findById(@Param("id") Long id);
    int insert(Admin admin);
    int update(Admin admin);
    int deleteById(@Param("id") Long id);
    List<Admin> findAll();
}