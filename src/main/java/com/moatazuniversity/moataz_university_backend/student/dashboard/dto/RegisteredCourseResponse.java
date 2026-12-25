package com.moatazuniversity.moataz_university_backend.student.dashboard.dto;

public record RegisteredCourseResponse(
        Long enrollmentId,
        String courseCode,
        String courseName,
        Integer creditHours,
        String sectionNumber,
        String instructorName,
        String status
) {
}
