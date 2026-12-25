package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndSectionId(Long studentId, Long sectionId);
    Optional<Enrollment> findByStudentIdAndSectionId(Long studentId, Long sectionId);
    long countBySectionIdAndStatus(Long sectionId, String status);
    @Query(value = """
    SELECT COALESCE(SUM(c.credit_hours), 0)
    FROM enrollments e
    JOIN course_sections cs ON cs.id = e.section_id
    JOIN courses c          ON c.id = cs.course_id
    WHERE e.student_id = :studentId
      AND cs.semester_id = :semesterId
      AND e.status = 'Registered'
    """, nativeQuery = true)
    int sumCreditHours(@Param("studentId") Long studentId,
                       @Param("semesterId") Long semesterId);
}