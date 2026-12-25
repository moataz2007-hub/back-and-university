package com.moatazuniversity.moataz_university_backend.student.dashboard;

import com.moatazuniversity.moataz_university_backend.student.dashboard.dto.StudentDashboardResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentDashboardController {

    @Autowired
   private StudentDashboardService dashboardService;

    @GetMapping
    public StudentDashboardResponse getDashboard() {
       return dashboardService.getDashboard();
    }
}