
package com.moatazuniversity.moataz_university_backend.student.announcements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    // Get announcements with optional search and category filters
    @GetMapping
    public List<AnnouncementResponse> getAnnouncements(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "All") String category
    ) {
        return announcementService.getAnnouncements(
                userDetails.getUsername(),
                search,
                category
        );
    }

    // Mark an announcement as read
    @PostMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id
    ) {
        announcementService.markAsRead(userDetails.getUsername(), id);
        return ResponseEntity.noContent().build();
    }
}
