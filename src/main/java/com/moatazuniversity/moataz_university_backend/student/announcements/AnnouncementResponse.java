package com.moatazuniversity.moataz_university_backend.student.announcements;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class AnnouncementResponse {
    private Long id;
    private String title;
    private String content;
    private String category;
    private LocalDateTime publishedAt;
    private boolean isPinned;
    private boolean isRead;
}