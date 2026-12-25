package com.moatazuniversity.moataz_university_backend.student.mycourses.dto;

import java.util.List;

public record RegisteredCourseResponse(
        Long enrollmentId,
        Long sectionId,
        String courseCode,
        String courseName,
        Integer creditHours,
        String sectionNumber,
        String instructorName,
        String status,
        List<ClassScheduleResponse> schedules
) {
}
