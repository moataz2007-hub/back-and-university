package com.moatazuniversity.moataz_university_backend.auth.dto;

public record LoginRequest(
        String studentNumber,
        String password
) {}