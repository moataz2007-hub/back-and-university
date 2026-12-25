package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.ClassSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassScheduleRepository extends JpaRepository<ClassSchedule, Long> {

    List<ClassSchedule> findBySectionId(Long sectionId);
}