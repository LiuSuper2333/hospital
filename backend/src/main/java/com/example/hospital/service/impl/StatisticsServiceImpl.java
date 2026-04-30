package com.example.hospital.service.impl;

import com.example.hospital.dto.StatisticsDTO;
import com.example.hospital.service.AppointmentService;
import com.example.hospital.service.DepartmentService;
import com.example.hospital.service.DoctorService;
import com.example.hospital.service.ScheduleService;
import com.example.hospital.service.StatisticsService;
import com.example.hospital.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private ScheduleService scheduleService;

    @Override
    public StatisticsDTO getStatistics() {
        StatisticsDTO stats = new StatisticsDTO();
        
        long totalAppointments = appointmentService.count();
        long completedAppointments = appointmentService.countByStatus(1);
        long canceledAppointments = appointmentService.countByStatus(2);
        
        stats.setTotalAppointments(totalAppointments);
        stats.setCompletedAppointments(completedAppointments);
        stats.setCanceledAppointments(canceledAppointments);
        
        double visitRate = totalAppointments > 0 ? (completedAppointments * 100.0 / totalAppointments) : 0;
        stats.setVisitRate(Math.round(visitRate * 100.0) / 100.0);
        
        stats.setDailyStats(generateDailyStats());
        stats.setDepartmentStats(generateDepartmentStats());
        
        return stats;
    }

    private List<StatisticsDTO.DailyStats> generateDailyStats() {
        List<StatisticsDTO.DailyStats> dailyStats = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        
        for (int i = 6; i >= 0; i--) {
            calendar.add(Calendar.DAY_OF_MONTH, -i);
            Date date = calendar.getTime();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            dailyStats.add(new StatisticsDTO.DailyStats(sdf.format(date), 0L));
            calendar.add(Calendar.DAY_OF_MONTH, i);
        }
        
        return dailyStats;
    }

    private List<StatisticsDTO.DepartmentStats> generateDepartmentStats() {
        List<StatisticsDTO.DepartmentStats> departmentStats = new ArrayList<>();
        departmentStats.add(new StatisticsDTO.DepartmentStats("内科", 150L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("外科", 120L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("妇产科", 90L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("儿科", 80L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("急诊科", 60L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("眼科", 45L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("口腔科", 40L));
        departmentStats.add(new StatisticsDTO.DepartmentStats("皮肤科", 35L));
        return departmentStats;
    }
}