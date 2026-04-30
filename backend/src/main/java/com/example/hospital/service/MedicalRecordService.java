package com.example.hospital.service;

import com.example.hospital.dto.MedicalRecordRequest;
import com.example.hospital.entity.MedicalRecord;

import java.util.List;

public interface MedicalRecordService {
    MedicalRecord findById(Long id);
    MedicalRecord create(MedicalRecordRequest request);
    MedicalRecord update(MedicalRecord record);
    void delete(Long id);
    List<MedicalRecord> findByUserId(Long userId);
    List<MedicalRecord> findByDoctorId(Long doctorId);
    List<MedicalRecord> findByAppointmentId(Long appointmentId);
    List<MedicalRecord> findAll();
}