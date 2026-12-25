package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Announcement;
import com.moatazuniversity.moataz_university_backend.student.announcements.AnnouncementResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

   // List<Announcement> findByStatusOrderByIsPinnedDescPublishedAtDesc(String status);
   @Query(value = """
    SELECT a.*
    FROM announcements a
    WHERE UPPER(a.status) = 'PUBLISHED'
      AND (a.expires_at IS NULL OR a.expires_at > NOW())

      AND (
          :search = ''
          OR LOWER(a.title) LIKE LOWER(CONCAT('%', :search, '%'))
          OR LOWER(a.content) LIKE LOWER(CONCAT('%', :search, '%'))
      )

      AND (
          :category = 'All'
          OR a.category = :category
      )

    ORDER BY a.is_pinned DESC, a.published_at DESC
    """, nativeQuery = true)
   List<Announcement> findForStudent(
           @Param("search") String search,
           @Param("category") String category
   );
}