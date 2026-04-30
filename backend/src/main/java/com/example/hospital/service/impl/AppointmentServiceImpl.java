package com.example.hospital.service.impl;

import com.example.hospital.dto.AppointmentRequest;
import com.example.hospital.entity.Appointment;
import com.example.hospital.entity.Schedule;
import com.example.hospital.mapper.AppointmentMapper;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private ScheduleService scheduleService;

    @Override
    public Appointment findById(Long id) {
        return appointmentMapper.findById(id);
    }

    @Override
    public Appointment create(AppointmentRequest request) {
        Schedule schedule = scheduleService.findById(request.getScheduleId());
        if (schedule == null || schedule.getRemainingQuota() <= 0) {
            throw new IllegalArgumentException("号源不足");
        }
        
        Appointment appointment = new Appointment();
        appointment.setUserId(request.getUserId());
        appointment.setDoctorId(request.getDoctorId());
        appointment.setScheduleId(request.getScheduleId());
        appointment.setStatus(0);
        appointment.setAppointmentTime(new Date());
        
        appointmentMapper.insert(appointment);
        scheduleService.decreaseQuota(request.getScheduleId());
        
        return appointment;
    }

    @Override
    public Appointment update(Appointment appointment) {
        appointmentMapper.update(appointment);
        return appointmentMapper.findById(appointment.getId());
    }

    @Override
    public void delete(Long id) {
        Appointment appointment = appointmentMapper.findById(id);
        if (appointment != null && appointment.getStatus() == 0) {
            scheduleService.increaseQuota(appointment.getScheduleId());
        }
        appointmentMapper.deleteById(id);
    }

    @Override
    public List<Appointment> findByUserId(Long userId) {
        return appointmentMapper.findByUserId(userId);
    }

    @Override
    public List<Appointment> findByDoctorId(Long doctorId) {
        return appointmentMapper.findByDoctorId(doctorId);
    }

    @Override
    public List<Appointment> findByDoctorIdAndDate(Long doctorId, Date date) {
        return appointmentMapper.findByDoctorIdAndDate(doctorId, date);
    }

    @Override
    public List<Appointment> findAll() {
        return appointmentMapper.findAll();
    }

    @Override
    public List<Appointment> findByStatus(Integer status) {
        return appointmentMapper.findByStatus(status);
    }

    @Override
    public boolean cancel(Long appointmentId) {
        Appointment appointment = appointmentMapper.findById(appointmentId);
        if (appointment != null && appointment.getStatus() == 0) {
            appointment.setStatus(2);
            appointmentMapper.update(appointment);
            scheduleService.increaseQuota(appointment.getScheduleId());
            return true;
        }
        return false;
    }

    @Override
    public boolean complete(Long appointmentId) {
        Appointment appointment = appointmentMapper.findById(appointmentId);
        if (appointment != null && appointment.getStatus() == 0) {
            appointment.setStatus(1);
            appointment.setVisitTime(new Date());
            appointmentMapper.update(appointment);
            return true;
        }
        return false;
    }

    @Override
    public long count() {
        return appointmentMapper.count();
    }

    @Override
    public long countByStatus(Integer status) {
        return appointmentMapper.countByStatus(status);
    }

    @Override
    public List<Appointment> findRecentAppointments(Integer days) {
        return appointmentMapper.findRecentAppointments(days);
    }

    @Override
    public List<Appointment> findByDepartmentId(Long departmentId) {
        return appointmentMapper.findByDepartmentId(departmentId);
    }
}