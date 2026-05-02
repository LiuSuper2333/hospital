package com.example.hospital.service.impl;

import com.example.hospital.dto.StatisticsDTO;
import com.example.hospital.entity.Appointment;
import com.example.hospital.mapper.AppointmentMapper;
import com.example.hospital.mapper.DepartmentMapper;
import com.example.hospital.mapper.DoctorMapper;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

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

        long totalPatients = userService.countByRole(2);
        long totalDoctors = doctorService.count();
        long totalDepartments = departmentService.count();

        stats.setTotalPatients(totalPatients);
        stats.setTotalDoctors(totalDoctors);
        stats.setTotalDepartments(totalDepartments);

        stats.setDailyStats(generateDailyStats());
        stats.setDepartmentStats(generateDepartmentStats());

        return stats;
    }

    private List<StatisticsDTO.DailyStats> generateDailyStats() {
        List<StatisticsDTO.DailyStats> dailyStats = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();

        Map<String, Long> countMap = new HashMap<>();
        List<Appointment> recentAppointments = appointmentMapper.findRecentAppointments(7);
        for (Appointment appt : recentAppointments) {
            if (appt.getCreatedAt() != null) {
                Calendar cal = Calendar.getInstance();
                cal.setTime(appt.getCreatedAt());
                String dateKey = (cal.get(Calendar.MONTH) + 1) + "-" + cal.get(Calendar.DAY_OF_MONTH);
                countMap.put(dateKey, countMap.getOrDefault(dateKey, 0L) + 1);
            }
        }

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MM-dd");
        for (int i = 6; i >= 0; i--) {
            calendar.add(Calendar.DAY_OF_MONTH, -i);
            Date date = calendar.getTime();
            String dateKey = (calendar.get(Calendar.MONTH) + 1) + "-" + calendar.get(Calendar.DAY_OF_MONTH);
            String dateStr = sdf.format(date);
            long count = countMap.getOrDefault(dateKey, 0L);
            dailyStats.add(new StatisticsDTO.DailyStats(dateStr, count));
            calendar.add(Calendar.DAY_OF_MONTH, i);
        }

        return dailyStats;
    }

    private List<StatisticsDTO.DepartmentStats> generateDepartmentStats() {
        List<StatisticsDTO.DepartmentStats> departmentStats = new ArrayList<>();

        try {
            List<Map<String, Object>> deptCounts = departmentMapper.countByDepartment();
            for (Map<String, Object> row : deptCounts) {
                String deptName = (String) row.get("name");
                Long count = ((Number) row.get("count")).longValue();
                departmentStats.add(new StatisticsDTO.DepartmentStats(deptName, count));
            }
        } catch (Exception e) {
            departmentStats.add(new StatisticsDTO.DepartmentStats("内科", 0L));
            departmentStats.add(new StatisticsDTO.DepartmentStats("外科", 0L));
            departmentStats.add(new StatisticsDTO.DepartmentStats("妇产科", 0L));
            departmentStats.add(new StatisticsDTO.DepartmentStats("儿科", 0L));
        }

        return departmentStats;
    }
}