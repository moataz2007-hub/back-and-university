package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Section;
import com.moatazuniversity.moataz_university_backend.student.registration.dto.AvailableSectionResponse;
import com.moatazuniversity.moataz_university_backend.student.registration.dto.CourseRegistrationResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SectionRepository
        extends JpaRepository<Section, Long> {

    @Query("""
    SELECT new com.moatazuniversity.moataz_university_backend.student.registration.dto.AvailableSectionResponse(
        s.id,
        c.courseCode,
        c.name,
        c.creditHours,
        s.instructorName,
        null,
        false
    )
    FROM Section s
    JOIN Course c ON c.id = s.courseId
    JOIN MajorCourse mc ON mc.id.courseId = s.courseId
    WHERE mc.id.majorId = :majorId
""")
    List<AvailableSectionResponse> findSectionsByMajorId(
            @Param("majorId") Long majorId
    );
       @Modifying
    @Query(value = """
    UPDATE course_sections
    SET enrolled_count = enrolled_count + 1
    WHERE id = :sectionId
      AND (capacity IS NULL OR enrolled_count < capacity)
    """, nativeQuery = true)
    int incrementIfAvailable(@Param("sectionId") Long sectionId);
    @Modifying
    @Query(value = """
    UPDATE course_sections
    SET enrolled_count = enrolled_count - 1
    WHERE id = :sectionId AND enrolled_count > 0
    """, nativeQuery = true)
    int decrement(@Param("sectionId") Long sectionId);
    @Query(value = """
    SELECT c.credit_hours
    FROM course_sections cs
    JOIN courses c ON c.id = cs.course_id
    WHERE cs.id = :sectionId
    """, nativeQuery = true)
    int findCreditHoursBySectionId(
            @Param("sectionId") Long sectionId
    );
    @Query(value = """
    SELECT *
    FROM course_sections
    WHERE id = :sectionId
    """, nativeQuery = true)
    Optional<Section> findSectionByIdForSeats(
            @Param("sectionId") Long sectionId
    );
}