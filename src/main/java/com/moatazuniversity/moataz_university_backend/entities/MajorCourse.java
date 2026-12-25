package com.moatazuniversity.moataz_university_backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "major_courses")
@Getter
@Setter
public class MajorCourse {

    @EmbeddedId
    private MajorCourseId id;
}