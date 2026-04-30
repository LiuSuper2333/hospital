package com.example.hospital.controller;

import com.example.hospital.dto.MedicalRecordRequest;
import com.example.hospital.dto.Response;
import com.example.hospital.entity.MedicalRecord;
import com.example.hospital.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medical-record")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @GetMapping("/{id}")
    public Response getMedicalRecord(@PathVariable Long id) {
        MedicalRecord record = medicalRecordService.findById(id);
        if (record != null) {
            return Response.success(record);
        }
        return Response.error(404, "病历不存在");
    }

    @PostMapping
    public Response createMedicalRecord(@RequestBody MedicalRecordRequest request) {
        MedicalRecord record = medicalRecordService.create(request);
        return Response.success("创建成功", record);
    }

    @PutMapping("/{id}")
    public Response updateMedicalRecord(@PathVariable Long id, @RequestBody MedicalRecord record) {
        record.setId(id);
        MedicalRecord updated = medicalRecordService.update(record);
        return Response.success("更新成功", updated);
    }

    @DeleteMapping("/{id}")
    public Response deleteMedicalRecord(@PathVariable Long id) {
        medicalRecordService.delete(id);
        return Response.success("删除成功");
    }

    @GetMapping("/user/{userId}")
    public Response getMedicalRecordsByUser(@PathVariable Long userId) {
        List<MedicalRecord> records = medicalRecordService.findByUserId(userId);
        return Response.success(records);
    }

    @GetMapping("/doctor/{doctorId}")
    public Response getMedicalRecordsByDoctor(@PathVariable Long doctorId) {
        List<MedicalRecord> records = medicalRecordService.findByDoctorId(doctorId);
        return Response.success(records);
    }

    @GetMapping("/appointment/{appointmentId}")
    public Response getMedicalRecordsByAppointment(@PathVariable Long appointmentId) {
        List<MedicalRecord> records = medicalRecordService.findByAppointmentId(appointmentId);
        return Response.success(records);
    }

    @GetMapping
    public Response getAllMedicalRecords() {
        List<MedicalRecord> records = medicalRecordService.findAll();
        return Response.success(records);
    }
}