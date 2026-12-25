package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(value = """
        SELECT COALESCE(SUM(c.credit_hours), 0)
        FROM enrollments e
        JOIN course_sections cs ON e.section_id = cs.id
        JOIN courses c ON cs.course_id = c.id
        WHERE e.student_id = :studentId
        AND e.status = 'Registered'
        """, nativeQuery = true)
    Integer getRegisteredHours(@Param("studentId") Long studentId);
    Optional<Student> findByStudentNumber(String studentNumber);
}