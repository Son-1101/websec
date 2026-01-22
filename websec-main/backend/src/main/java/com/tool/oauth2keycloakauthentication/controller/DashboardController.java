package com.tool.oauth2keycloakauthentication.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    // API này chỉ dành cho GIÁO VIÊN (Role: TEACHER)
    @GetMapping("/teacher")
    @PreAuthorize("hasRole('TEACHER')")
    public Map<String, Object> getTeacherDashboardData() {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Chào mừng Giáo viên!");
        data.put("totalStudents", 45);
        data.put("classes", new String[]{"Lớp 12A", "Lớp 11B", "Lớp 10C"});
        return data;
    }

    // API này chỉ dành cho HỌC SINH (Role: STUDENT)
    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public Map<String, Object> getStudentDashboardData() {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Chào mừng Học sinh!");
        data.put("gpa", 8.5);
        data.put("upcomingExams", "Toán, Lý (Thứ 2 tuần sau)");
        return data;
    }
}