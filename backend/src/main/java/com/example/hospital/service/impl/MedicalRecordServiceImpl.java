package com.example.hospital.service.impl;

import com.example.hospital.dto.MedicalRecordRequest;
import com.example.hospital.entity.MedicalRecord;
import com.example.hospital.mapper.MedicalRecordMapper;
import com.example.hospital.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordMapper medicalRecordMapper;

    @Override
    public MedicalRecord findById(Long id) {
        return medicalRecordMapper.findById(id);
    }

    @Override
    public MedicalRecord create(MedicalRecordRequest request) {
        MedicalRecord record = new MedicalRecord();
        record.setAppointmentId(request.getAppointmentId());
        record.setUserId(request.getUserId());
        record.setDoctorId(request.getDoctorId());
        record.setSymptoms(request.getSymptoms());
        record.setDiagnosis(request.getDiagnosis());
        record.setAdvice(request.getAdvice());
        record.setRecordTime(new Date());
        medicalRecordMapper.insert(record);
        return record;
    }

    @Override
    public MedicalRecord update(MedicalRecord record) {
        medicalRecordMapper.update(record);
        return medicalRecordMapper.findById(record.getId());
    }

    @Override
    public void delete(Long id) {
        medicalRecordMapper.deleteById(id);
    }

    @Override
    public List<MedicalRecord> findByUserId(Long userId) {
        return medicalRecordMapper.findByUserId(userId);
    }

    @Override
    public List<MedicalRecord> findByDoctorId(Long doctorId) {
        return medicalRecordMapper.findByDoctorId(doctorId);
    }

    @Override
    public List<MedicalRecord> findByAppointmentId(Long appointmentId) {
        return medicalRecordMapper.findByAppointmentId(appointmentId);
    }

    @Override
    public List<MedicalRecord> findAll() {
        return medicalRecordMapper.findAll();
    }
}