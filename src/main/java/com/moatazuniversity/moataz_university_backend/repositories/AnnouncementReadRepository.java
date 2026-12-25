package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.AnnouncementRead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface AnnouncementReadRepository extends JpaRepository<AnnouncementRead, Long> {


        @Query("""
        SELECT ar.announcementId
        FROM AnnouncementRead ar
        WHERE ar.studentId = :studentId
    """)
        Set<Long> findAnnouncementIdsByStudentId(
                @Param("studentId") Long studentId
        );

        boolean existsByStudentIdAndAnnouncementId(
                Long studentId,
                Long announcementId
        );

}