package com.example.hospital.controller;

import com.example.hospital.dto.LoginRequest;
import com.example.hospital.dto.Response;
import com.example.hospital.entity.Doctor;
import com.example.hospital.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest request) {
        Doctor doctor = doctorService.login(request.getUsername(), request.getPassword());
        if (doctor != null) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", doctor.getId());
            data.put("username", doctor.getUsername());
            data.put("name", doctor.getName());
            data.put("title", doctor.getTitle());
            data.put("departmentId", doctor.getDepartmentId());
            data.put("role", "doctor");
            return Response.success("登录成功", data);
        }
        return Response.error(401, "用户名或密码错误");
    }

    @GetMapping("/{id}")
    public Response getDoctor(@PathVariable Long id) {
        Doctor doctor = doctorService.findById(id);
        if (doctor != null) {
            return Response.success(doctor);
        }
        return Response.error(404, "医生不存在");
    }

    @PostMapping
    public Response createDoctor(@RequestBody Doctor doctor) {
        try {
            Doctor created = doctorService.save(doctor);
            return Response.success("创建成功", created);
        } catch (IllegalArgumentException e) {
            return Response.error(400, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Response updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        doctor.setId(id);
        Doctor updated = doctorService.update(doctor);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteDoctor(@PathVariable Long id) {
        doctorService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping
    public Response getAllDoctors() {
        List<Doctor> doctors = doctorService.findAll();
        return Response.success(doctors);
    }

    @GetMapping("/department/{departmentId}")
    public Response getDoctorsByDepartment(@PathVariable Long departmentId) {
        List<Doctor> doctors = doctorService.findByDepartmentId(departmentId);
        return Response.success(doctors);
    }
}