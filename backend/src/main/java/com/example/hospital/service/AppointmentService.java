package com.example.hospital.service;

import com.example.hospital.dto.AppointmentRequest;
import com.example.hospital.entity.Appointment;

import java.util.Date;
import java.util.List;

public interface AppointmentService {
    Appointment findById(Long id);
    Appointment create(AppointmentRequest request);
    Appointment update(Appointment appointment);
    void delete(Long id);
    List<Appointment> findByUserId(Long userId);
    List<Appointment> findByDoctorId(Long doctorId);
    List<Appointment> findByDoctorIdAndDate(Long doctorId, Date date);
    List<Appointment> findAll();
    List<Appointment> findByStatus(Integer status);
    boolean cancel(Long appointmentId);
    boolean complete(Long appointmentId);
    long count();
    long countByStatus(Integer status);
    List<Appointment> findRecentAppointments(Integer days);
    List<Appointment> findByDepartmentId(Long departmentId);
}