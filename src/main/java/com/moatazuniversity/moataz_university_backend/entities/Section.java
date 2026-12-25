package com.moatazuniversity.moataz_university_backend.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "course_sections")
@Data
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "semester_id")
    private Long semesterId;

    @Column(name = "section_number")
    private String sectionNumber;

    @Column(name = "instructor_name")
    private String instructorName;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "enrolled_count")
    private Integer enrolledCount;
}