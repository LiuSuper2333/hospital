package com.example.hospital.service;

import com.example.hospital.dto.ScheduleRequest;
import com.example.hospital.entity.Schedule;

import java.util.Date;
import java.util.List;

public interface ScheduleService {
    Schedule findById(Long id);
    Schedule save(ScheduleRequest request);
    Schedule update(Schedule schedule);
    void delete(Long id);
    List<Schedule> findAll();
    List<Schedule> findByDoctorId(Long doctorId);
    List<Schedule> findByDoctorIdAndDate(Long doctorId, Date date);
    List<Schedule> findByDate(Date date);
    boolean decreaseQuota(Long scheduleId);
    boolean increaseQuota(Long scheduleId);
    long count();
}