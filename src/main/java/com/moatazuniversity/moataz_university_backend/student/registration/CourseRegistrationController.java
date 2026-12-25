package com.moatazuniversity.moataz_university_backend.student.registration;

import com.moatazuniversity.moataz_university_backend.entities.Section;
import com.moatazuniversity.moataz_university_backend.student.registration.dto.AvailableSectionResponse;
import com.moatazuniversity.moataz_university_backend.student.registration.dto.CourseRegistrationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student/course-registration")
public class CourseRegistrationController {

    private final CourseRegistrationService courseRegistrationService;

    public CourseRegistrationController(CourseRegistrationService courseRegistrationService) {
        this.courseRegistrationService = courseRegistrationService;
    }

    // 1. عرض الشعب المتاحة مع حالة التسجيل
    @GetMapping
    public CourseRegistrationResponse getAvailableSections(
            @AuthenticationPrincipal UserDetails userDetails) {

        return courseRegistrationService.getAvailableSections(
                userDetails.getUsername()
        );
    }

    // 2. التسجيل بشعبة
    @PostMapping("/{sectionId}")
    public ResponseEntity<Map<String, String>> register(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long sectionId) {
        courseRegistrationService.register(userDetails.getUsername(), sectionId);
        return ResponseEntity.ok(Map.of("message", "Registered successfully"));
   }

    // 3. إلغاء التسجيل
    @DeleteMapping("/{sectionId}")
    public ResponseEntity<Map<String, String>> cancel(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long sectionId) {
        courseRegistrationService.cancel(userDetails.getUsername(), sectionId);
        return ResponseEntity.ok(Map.of("message", "Registration cancelled"));
    }
}