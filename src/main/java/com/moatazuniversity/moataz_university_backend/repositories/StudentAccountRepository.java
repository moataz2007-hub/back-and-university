package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.StudentAccount;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentAccountRepository
        extends JpaRepository<StudentAccount, Long> {

    @Query(value = """
            SELECT sa.*
            FROM student_accounts sa
            JOIN students s ON s.id = sa.student_id
            WHERE s.student_number = :studentNumber
            """, nativeQuery = true)
    Optional<StudentAccount> findByStudentNumber(
            @Param("studentNumber") String studentNumber
    );

}