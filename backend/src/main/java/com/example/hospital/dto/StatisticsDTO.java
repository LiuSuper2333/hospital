package com.example.hospital.dto;

import java.util.List;

public class StatisticsDTO {
    private Long totalAppointments;
    private Long completedAppointments;
    private Long canceledAppointments;
    private Double visitRate;
    private Long totalPatients;
    private Long totalDoctors;
    private Long totalDepartments;
    private List<DailyStats> dailyStats;
    private List<DepartmentStats> departmentStats;

    public StatisticsDTO() {}

    public Long getTotalAppointments() { return totalAppointments; }
    public void setTotalAppointments(Long totalAppointments) { this.totalAppointments = totalAppointments; }
    public Long getCompletedAppointments() { return completedAppointments; }
    public void setCompletedAppointments(Long completedAppointments) { this.completedAppointments = completedAppointments; }
    public Long getCanceledAppointments() { return canceledAppointments; }
    public void setCanceledAppointments(Long canceledAppointments) { this.canceledAppointments = canceledAppointments; }
    public Double getVisitRate() { return visitRate; }
    public void setVisitRate(Double visitRate) { this.visitRate = visitRate; }
    public Long getTotalPatients() { return totalPatients; }
    public void setTotalPatients(Long totalPatients) { this.totalPatients = totalPatients; }
    public Long getTotalDoctors() { return totalDoctors; }
    public void setTotalDoctors(Long totalDoctors) { this.totalDoctors = totalDoctors; }
    public Long getTotalDepartments() { return totalDepartments; }
    public void setTotalDepartments(Long totalDepartments) { this.totalDepartments = totalDepartments; }
    public List<DailyStats> getDailyStats() { return dailyStats; }
    public void setDailyStats(List<DailyStats> dailyStats) { this.dailyStats = dailyStats; }
    public List<DepartmentStats> getDepartmentStats() { return departmentStats; }
    public void setDepartmentStats(List<DepartmentStats> departmentStats) { this.departmentStats = departmentStats; }

    public static class DailyStats {
        private String date;
        private Long count;

        public DailyStats() {}

        public DailyStats(String date, Long count) {
            this.date = date;
            this.count = count;
        }

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        public Long getCount() { return count; }
        public void setCount(Long count) { this.count = count; }
    }

    public static class DepartmentStats {
        private String departmentName;
        private Long count;

        public DepartmentStats() {}

        public DepartmentStats(String departmentName, Long count) {
            this.departmentName = departmentName;
            this.count = count;
        }

        public String getDepartmentName() { return departmentName; }
        public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
        public Long getCount() { return count; }
        public void setCount(Long count) { this.count = count; }
    }
}