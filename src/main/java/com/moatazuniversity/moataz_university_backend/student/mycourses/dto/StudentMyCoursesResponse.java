
package com.moatazuniversity.moataz_university_backend.student.mycourses.dto;

import java.util.List;

public record StudentMyCoursesResponse(
        Long studentId,
        String studentNumber,
        String fullName,
        List<RegisteredCourseResponse> courses
) {
}
