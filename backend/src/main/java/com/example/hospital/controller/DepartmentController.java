package com.example.hospital.controller;

import com.example.hospital.dto.Response;
import com.example.hospital.entity.Department;
import com.example.hospital.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/{id}")
    public Response getDepartment(@PathVariable Long id) {
        Department department = departmentService.findById(id);
        if (department != null) {
            return Response.success(department);
        }
        return Response.error(404, "科室不存在");
    }

    @PostMapping
    public Response createDepartment(@RequestBody Department department) {
        try {
            Department created = departmentService.save(department);
            return Response.success("创建成功", created);
        } catch (IllegalArgumentException e) {
            return Response.error(400, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Response updateDepartment(@PathVariable Long id, @RequestBody Department department) {
        department.setId(id);
        Department updated = departmentService.update(department);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteDepartment(@PathVariable Long id) {
        departmentService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping
    public Response getAllDepartments() {
        List<Department> departments = departmentService.findAll();
        return Response.success(departments);
    }
}