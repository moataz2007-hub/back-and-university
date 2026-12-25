package com.moatazuniversity.moataz_university_backend.entities;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MajorCourseId implements Serializable {

    private Long majorId;
    private Long courseId;
}