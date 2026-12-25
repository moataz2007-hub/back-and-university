package com.moatazuniversity.moataz_university_backend.student.registration.websocket;

public record SectionSeatsUpdateDTO(
        Long sectionId,
        Integer capacity,
        Integer enrolledCount,
        Integer availableSeats
) {
}