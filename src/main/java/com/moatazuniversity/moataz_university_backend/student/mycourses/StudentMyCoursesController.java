package com.moatazuniversity.moataz_university_backend.student.mycourses;

import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.StudentMyCoursesResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/my-courses")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentMyCoursesController {

    @Autowired
    private StudentMyCoursesServices studentMyCoursesServices;

    @GetMapping
    public StudentMyCoursesResponse getMyCourses(
            @AuthenticationPrincipal UserDetails userDetails) {
        return studentMyCoursesServices.getMyCourses(userDetails.getUsername());
    }
}
