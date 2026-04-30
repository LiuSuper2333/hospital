package com.example.hospital.controller;

import com.example.hospital.dto.LoginRequest;
import com.example.hospital.dto.Response;
import com.example.hospital.entity.Admin;
import com.example.hospital.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest request) {
        Admin admin = adminService.login(request.getUsername(), request.getPassword());
        if (admin != null) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", admin.getId());
            data.put("username", admin.getUsername());
            data.put("name", admin.getName());
            data.put("role", "admin");
            return Response.success("登录成功", data);
        }
        return Response.error(401, "用户名或密码错误");
    }

    @GetMapping("/{id}")
    public Response getAdmin(@PathVariable Long id) {
        Admin admin = adminService.findById(id);
        if (admin != null) {
            return Response.success(admin);
        }
        return Response.error(404, "管理员不存在");
    }

    @PutMapping("/{id}")
    public Response updateAdmin(@PathVariable Long id, @RequestBody Admin admin) {
        admin.setId(id);
        Admin updated = adminService.update(admin);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteAdmin(@PathVariable Long id) {
        adminService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping
    public Response getAllAdmins() {
        List<Admin> admins = adminService.findAll();
        return Response.success(admins);
    }
}