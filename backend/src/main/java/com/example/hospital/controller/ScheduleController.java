package com.example.hospital.controller;

import com.example.hospital.dto.Response;
import com.example.hospital.dto.ScheduleRequest;
import com.example.hospital.entity.Schedule;
import com.example.hospital.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @GetMapping("/{id}")
    public Response getSchedule(@PathVariable Long id) {
        Schedule schedule = scheduleService.findById(id);
        if (schedule != null) {
            return Response.success(schedule);
        }
        return Response.error(404, "排班不存在");
    }

    @PostMapping
    public Response createSchedule(@RequestBody ScheduleRequest request) {
        try {
            Schedule schedule = scheduleService.save(request);
            return Response.success("创建成功", schedule);
        } catch (IllegalArgumentException e) {
            return Response.error(400, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public Response updateSchedule(@PathVariable Long id, @RequestBody Schedule schedule) {
        schedule.setId(id);
        Schedule updated = scheduleService.update(schedule);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteSchedule(@PathVariable Long id) {
        scheduleService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping
    public Response getAllSchedules() {
        List<Schedule> schedules = scheduleService.findAll();
        return Response.success(schedules);
    }

    @GetMapping("/doctor/{doctorId}")
    public Response getSchedulesByDoctor(@PathVariable Long doctorId) {
        List<Schedule> schedules = scheduleService.findByDoctorId(doctorId);
        return Response.success(schedules);
    }

    @GetMapping("/doctor/{doctorId}/date/{date}")
    public Response getSchedulesByDoctorAndDate(@PathVariable Long doctorId, @PathVariable String date) {
        try {
            Date d = new SimpleDateFormat("yyyy-MM-dd").parse(date);
            List<Schedule> schedules = scheduleService.findByDoctorIdAndDate(doctorId, d);
            return Response.success(schedules);
        } catch (ParseException e) {
            return Response.error(400, "日期格式错误");
        }
    }

    @GetMapping("/date/{date}")
    public Response getSchedulesByDate(@PathVariable String date) {
        try {
            Date d = new SimpleDateFormat("yyyy-MM-dd").parse(date);
            List<Schedule> schedules = scheduleService.findByDate(d);
            return Response.success(schedules);
        } catch (ParseException e) {
            return Response.error(400, "日期格式错误");
        }
    }
}