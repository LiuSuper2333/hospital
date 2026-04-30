package com.example.hospital.mapper;

import com.example.hospital.entity.MedicalRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MedicalRecordMapper {
    MedicalRecord findById(@Param("id") Long id);
    int insert(MedicalRecord record);
    int update(MedicalRecord record);
    int deleteById(@Param("id") Long id);
    List<MedicalRecord> findByUserId(@Param("userId") Long userId);
    List<MedicalRecord> findByDoctorId(@Param("doctorId") Long doctorId);
    List<MedicalRecord> findByAppointmentId(@Param("appointmentId") Long appointmentId);
    List<MedicalRecord> findAll();
}