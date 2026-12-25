package com.moatazuniversity.moataz_university_backend.auth.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        String studentNumber,
        Boolean mustChangePassword
) {
}