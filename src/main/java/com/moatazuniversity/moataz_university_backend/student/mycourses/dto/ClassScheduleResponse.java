package com.moatazuniversity.moataz_university_backend.student.mycourses.dto;

import java.time.LocalTime;

public record ClassScheduleResponse(
        String dayOfWeek,
        LocalTime startTime,
        LocalTime endTime,
        String room
) {}