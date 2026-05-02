package com.example.hospital.mapper;

import com.example.hospital.entity.Schedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface ScheduleMapper {
    Schedule findById(@Param("id") Long id);
    int insert(Schedule schedule);
    int update(Schedule schedule);
    int deleteById(@Param("id") Long id);
    List<Schedule> findAll();
    List<Schedule> findByDoctorId(@Param("doctorId") Long doctorId);
    List<Schedule> findByDoctorIdAndDate(@Param("doctorId") Long doctorId, @Param("date") Date date);
    List<Schedule> findByDate(@Param("date") Date date);
    int updateRemainingQuota(@Param("id") Long id, @Param("remainingQuota") Integer remainingQuota);
    int count();
}