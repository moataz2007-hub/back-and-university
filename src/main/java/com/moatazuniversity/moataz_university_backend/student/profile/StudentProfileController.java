package com.moatazuniversity.moataz_university_backend.student.profile;

import com.moatazuniversity.moataz_university_backend.student.profile.dto.StudentProfileResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/profile")
public class StudentProfileController {

    @Autowired
    private StudentProfileServices studentProfileServices;

    @GetMapping
    public StudentProfileResponse getProfile(@AuthenticationPrincipal UserDetails userDetails) {
        String studentNumber = userDetails.getUsername();
        return studentProfileServices.getProfile(studentNumber);
    }
}