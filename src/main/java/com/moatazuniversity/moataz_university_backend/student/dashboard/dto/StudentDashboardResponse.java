
package com.moatazuniversity.moataz_university_backend.student.dashboard.dto;

import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.RegisteredCourseResponse;

import java.time.LocalDate;
import java.util.List;

public record StudentDashboardResponse(
        Long id,
        String studentNumber,
        String fullName,
        String email,
        String phone,
        LocalDate dateOfBirth,
        String address,
        String academicStatus,
        Integer enrollmentYear,
        String major,
        String faculty,
        Integer registeredHours,
        List<RegisteredCourseResponse> registeredCourses
) {
}
