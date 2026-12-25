
package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Enrollment;
import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.RegisteredCourseResponse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RegisteredCourseRepository
        extends JpaRepository<Enrollment, Long> {

    @Query("""
        SELECT new com.moatazuniversity.moataz_university_backend.student.mycourses.dto.RegisteredCourseResponse(
            e.id,
            e.sectionId,
            c.courseCode,
            c.name,
            c.creditHours,
            cs.sectionNumber,
            cs.instructorName,
            e.status,
            null
        )
        FROM Enrollment e
        JOIN CourseSection cs ON e.sectionId = cs.id
        JOIN Course c ON cs.courseId = c.id
        WHERE e.studentId = :studentId
          AND e.status = 'Registered'
        ORDER BY c.courseCode
        """)
    List<RegisteredCourseResponse> getRegisteredCourses(
            @Param("studentId") Long studentId
    );
}
