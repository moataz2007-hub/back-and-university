package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.MajorCourse;
import com.moatazuniversity.moataz_university_backend.entities.MajorCourseId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MajorCourseRepository extends JpaRepository<MajorCourse, MajorCourseId> {

    // سطور major_courses الخاصة بتخصص معيّن
    @Query("""
        SELECT mc
        FROM MajorCourse mc
        WHERE mc.id.majorId = :majorId
    """)
    List<MajorCourse> findByMajorId(@Param("majorId") Long majorId);

    // هل هاي المادة ضمن هاد التخصص؟ (فحص التسجيل)
    @Query("""
        SELECT COUNT(mc) > 0
        FROM MajorCourse mc
        WHERE mc.id.majorId = :majorId
          AND mc.id.courseId = :courseId
    """)
    boolean existsByMajorIdAndCourseId(@Param("majorId") Long majorId,
                                       @Param("courseId") Long courseId);
}