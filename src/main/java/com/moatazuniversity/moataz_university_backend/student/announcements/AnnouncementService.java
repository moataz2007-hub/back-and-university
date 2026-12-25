package com.moatazuniversity.moataz_university_backend.student.announcements;

import com.moatazuniversity.moataz_university_backend.entities.Announcement;
import com.moatazuniversity.moataz_university_backend.entities.AnnouncementRead;
import com.moatazuniversity.moataz_university_backend.entities.Student;
import com.moatazuniversity.moataz_university_backend.repositories.AnnouncementReadRepository;
import com.moatazuniversity.moataz_university_backend.repositories.AnnouncementRepository;

import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final AnnouncementReadRepository announcementReadRepository;
    private final StudentRepository studentRepository;

    // Constructor Injection
    public AnnouncementService(
            AnnouncementRepository announcementRepository,
            AnnouncementReadRepository announcementReadRepository,
            StudentRepository studentRepository
    ) {
        this.announcementRepository = announcementRepository;
        this.announcementReadRepository = announcementReadRepository;
        this.studentRepository = studentRepository;
    }


    // Get announcements for a student
    @Transactional(readOnly = true)
    public List<AnnouncementResponse> getAnnouncements(
            String username,
            String search,
            String category
    ) {

        // Step 1: Find student
        Student student = studentRepository
                .findByStudentNumber(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        // Step 2: Get announcements
        List<Announcement> announcements =
                announcementRepository.findForStudent(

                        search,
                        category
                );

        // Step 3: Get all read announcement IDs
        Set<Long> readIds =
                announcementReadRepository
                        .findAnnouncementIdsByStudentId(student.getId());

        // Step 4: Convert announcements to responses
        return announcements.stream()
                .map(announcement -> {

                    // Check if this announcement was read
                    boolean isRead =
                            readIds.contains(announcement.getId());

                    // Create response object
                    return new AnnouncementResponse(
                            announcement.getId(),
                            announcement.getTitle(),
                            announcement.getContent(),
                            announcement.getCategory(),
                            announcement.getPublishedAt(),
                            announcement.isPinned(),
                            isRead
                    );
                })
                .toList();
    }


    // Mark announcement as read
    @Transactional
    public void markAsRead(String username, Long id) {

        // Step 1: Find student
        Student student = studentRepository
                .findByStudentNumber(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        // Step 2: Find announcement
        Announcement announcement = announcementRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Announcement not found"
                ));

        // Step 3: Check if already read
        boolean alreadyRead =
                announcementReadRepository
                        .existsByStudentIdAndAnnouncementId(
                                student.getId(),
                                announcement.getId()
                        );

        // Step 4: Save only if not already read
        if (!alreadyRead) {

            AnnouncementRead announcementRead =
                    new AnnouncementRead();

            announcementRead.setStudentId(student.getId());

            announcementRead.setAnnouncementId(announcement.getId());

            announcementRead.setReadAt(LocalDateTime.now());

            announcementReadRepository.save(announcementRead);
        }
    }
}
