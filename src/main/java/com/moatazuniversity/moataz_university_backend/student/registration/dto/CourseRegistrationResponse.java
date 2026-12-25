package com.moatazuniversity.moataz_university_backend.student.registration.dto;

import lombok.Data;

import java.util.List;

@Data
public class CourseRegistrationResponse {

    private Integer registeredCourses;

    private Integer totalCreditHours;

    private List<AvailableSectionResponse> availableCourses;
}