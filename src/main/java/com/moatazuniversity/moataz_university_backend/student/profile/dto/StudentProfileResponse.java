package com.moatazuniversity.moataz_university_backend.student.profile.dto;


import java.time.LocalDate;

public record StudentProfileResponse(
        Long id,
        String studentNumber,
        String fullName,
        String email,
        String phone,
        LocalDate dateOfBirth,
        String address,
        String college,
        String major,
        String academicStatus,
        Integer enrollmentYear
) {
}
