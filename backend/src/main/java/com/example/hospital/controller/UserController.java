package com.example.hospital.controller;

import com.example.hospital.dto.LoginRequest;
import com.example.hospital.dto.RegisterRequest;
import com.example.hospital.dto.Response;
import com.example.hospital.entity.User;
import com.example.hospital.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest request) {
        User user = userService.login(request.getUsername(), request.getPassword());
        if (user != null) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("name", user.getName());
            data.put("phone", user.getPhone());
            data.put("role", "patient");
            return Response.success("登录成功", data);
        }
        return Response.error(401, "用户名或密码错误");
    }

    @PostMapping("/register")
    public Response register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request);
            return Response.success("注册成功", user);
        } catch (IllegalArgumentException e) {
            return Response.error(400, e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Response getUser(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null) {
            return Response.success(user);
        }
        return Response.error(404, "用户不存在");
    }

    @PutMapping("/{id}")
    public Response updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            user.setId(id);
            User updated = userService.update(user);
            if (updated == null) {
                return Response.error(404, "用户不存在");
            }
            return Response.success("更新成功", updated);
        } catch (Exception e) {
            e.printStackTrace();
            return Response.error(500, "更新失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Response deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping
    public Response getAllUsers() {
        List<User> users = userService.findAll();
        return Response.success(users);
    }
}