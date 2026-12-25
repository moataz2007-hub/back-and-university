package com.moatazuniversity.moataz_university_backend.student.registration.dto;

import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.ClassScheduleResponse;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AvailableSectionResponse {
    private Long sectionId;
    private String courseCode;
    private String courseName;
    private Integer creditHours;
    private String instructorName;
    private List<ClassScheduleResponse> schedules;
    private Boolean registered;
    private Integer capacity;
    private Integer enrolledCount;
    private Integer availableSeats;
}