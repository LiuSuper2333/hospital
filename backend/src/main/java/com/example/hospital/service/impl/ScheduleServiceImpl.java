package com.example.hospital.service.impl;

import com.example.hospital.dto.ScheduleRequest;
import com.example.hospital.entity.Schedule;
import com.example.hospital.mapper.ScheduleMapper;
import com.example.hospital.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Override
    public Schedule findById(Long id) {
        return scheduleMapper.findById(id);
    }

    @Override
    public Schedule save(ScheduleRequest request) {
        Schedule schedule = new Schedule();
        schedule.setDoctorId(request.getDoctorId());
        try {
            schedule.setDate(new SimpleDateFormat("yyyy-MM-dd").parse(request.getDate()));
        } catch (ParseException e) {
            throw new IllegalArgumentException("日期格式不正确");
        }
        schedule.setTimeSlot(request.getTimeSlot());
        schedule.setTotalQuota(request.getTotalQuota());
        schedule.setRemainingQuota(request.getTotalQuota());
        schedule.setStatus(1);
        scheduleMapper.insert(schedule);
        return schedule;
    }

    @Override
    public Schedule update(Schedule schedule) {
        scheduleMapper.update(schedule);
        return scheduleMapper.findById(schedule.getId());
    }

    @Override
    public void delete(Long id) {
        scheduleMapper.deleteById(id);
    }

    @Override
    public List<Schedule> findAll() {
        return scheduleMapper.findAll();
    }

    @Override
    public List<Schedule> findByDoctorId(Long doctorId) {
        return scheduleMapper.findByDoctorId(doctorId);
    }

    @Override
    public List<Schedule> findByDoctorIdAndDate(Long doctorId, Date date) {
        return scheduleMapper.findByDoctorIdAndDate(doctorId, date);
    }

    @Override
    public List<Schedule> findByDate(Date date) {
        return scheduleMapper.findByDate(date);
    }

    @Override
    public boolean decreaseQuota(Long scheduleId) {
        Schedule schedule = scheduleMapper.findById(scheduleId);
        if (schedule != null && schedule.getRemainingQuota() > 0) {
            scheduleMapper.updateRemainingQuota(scheduleId, schedule.getRemainingQuota() - 1);
            return true;
        }
        return false;
    }

    @Override
    public boolean increaseQuota(Long scheduleId) {
        Schedule schedule = scheduleMapper.findById(scheduleId);
        if (schedule != null && schedule.getRemainingQuota() < schedule.getTotalQuota()) {
            scheduleMapper.updateRemainingQuota(scheduleId, schedule.getRemainingQuota() + 1);
            return true;
        }
        return false;
    }

    @Override
    public long count() {
        return scheduleMapper.count();
    }
}