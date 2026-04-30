package com.example.hospital.controller;

import com.example.hospital.dto.AppointmentRequest;
import com.example.hospital.dto.Response;
import com.example.hospital.entity.Appointment;
import com.example.hospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/{id}")
    public Response getAppointment(@PathVariable Long id) {
        Appointment appointment = appointmentService.findById(id);
        if (appointment != null) {
            return Response.success(appointment);
        }
        return Response.error(404, "预约不存在");
    }

    @PostMapping
    public Response createAppointment(@RequestBody AppointmentRequest request) {
        try {
            Appointment appointment = appointmentService.create(request);
            return Response.success("预约成功", appointment);
        } catch (IllegalArgumentException e) {
            return Response.error(400, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Response updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        appointment.setId(id);
        Appointment updated = appointmentService.update(appointment);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteAppointment(@PathVariable Long id) {
        appointmentService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping("/user/{userId}")
    public Response getAppointmentsByUser(@PathVariable Long userId) {
        List<Appointment> appointments = appointmentService.findByUserId(userId);
        return Response.success(appointments);
    }

    @GetMapping("/doctor/{doctorId}")
    public Response getAppointmentsByDoctor(@PathVariable Long doctorId) {
        List<Appointment> appointments = appointmentService.findByDoctorId(doctorId);
        return Response.success(appointments);
    }

    @GetMapping("/doctor/{doctorId}/date/{date}")
    public Response getAppointmentsByDoctorAndDate(@PathVariable Long doctorId, @PathVariable String date) {
        try {
            Date d = new SimpleDateFormat("yyyy-MM-dd").parse(date);
            List<Appointment> appointments = appointmentService.findByDoctorIdAndDate(doctorId, d);
            return Response.success(appointments);
        } catch (ParseException e) {
            return Response.error(400, "日期格式错误");
        }
    }

    @GetMapping
    public Response getAllAppointments() {
        List<Appointment> appointments = appointmentService.findAll();
        return Response.success(appointments);
    }

    @PostMapping("/{id}/cancel")
    public Response cancelAppointment(@PathVariable Long id) {
        boolean success = appointmentService.cancel(id);
        if (success) {
            return Response.success("取消成功");
        }
        return Response.error(400, "取消失败");
    }

    @PostMapping("/{id}/complete")
    public Response completeAppointment(@PathVariable Long id) {
        boolean success = appointmentService.complete(id);
        if (success) {
            return Response.success("接诊成功");
        }
        return Response.error(400, "接诊失败");
    }
}