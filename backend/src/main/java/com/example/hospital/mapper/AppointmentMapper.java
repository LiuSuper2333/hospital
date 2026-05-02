package com.example.hospital.mapper;

import com.example.hospital.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface AppointmentMapper {
    Appointment findById(@Param("id") Long id);
    int insert(Appointment appointment);
    int update(Appointment appointment);
    int deleteById(@Param("id") Long id);
    List<Appointment> findByUserId(@Param("userId") Long userId);
    List<Appointment> findByDoctorId(@Param("doctorId") Long doctorId);
    List<Appointment> findByDoctorIdAndDate(@Param("doctorId") Long doctorId, @Param("date") Date date);
    List<Appointment> findAll();
    List<Appointment> findByStatus(@Param("status") Integer status);
    int count();
    int countByStatus(@Param("status") Integer status);
    List<Appointment> findRecentAppointments(@Param("days") Integer days);
    List<Appointment> findByDepartmentId(@Param("departmentId") Long departmentId);
    List<Appointment> findByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
    List<Appointment> findAllWithDepartment();
    int countByDepartmentId(@Param("departmentId") Long departmentId);
}