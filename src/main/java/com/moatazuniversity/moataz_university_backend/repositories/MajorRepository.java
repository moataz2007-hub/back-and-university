
package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.Major;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MajorRepository
        extends JpaRepository<Major, Long> {
}
