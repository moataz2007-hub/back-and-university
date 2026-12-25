package com.moatazuniversity.moataz_university_backend.auth.dto;

import java.time.LocalDate;

public record SignUpRequest(
        String studentNumber,
        String password,
        String fullName,
        String email,
        String phone,
        LocalDate dateOfBirth,
        String address,
        String academicStatus,
        Integer enrollmentYear,
        Long majorId
) {}