
package com.moatazuniversity.moataz_university_backend.student.profile;

import com.moatazuniversity.moataz_university_backend.entities.Faculty;
import com.moatazuniversity.moataz_university_backend.entities.Major;
import com.moatazuniversity.moataz_university_backend.entities.Student;

import com.moatazuniversity.moataz_university_backend.repositories.FacultyRepository;
import com.moatazuniversity.moataz_university_backend.repositories.MajorRepository;
import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;

import com.moatazuniversity.moataz_university_backend.student.profile.dto.StudentProfileResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentProfileServices {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private MajorRepository majorRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    public StudentProfileResponse getProfile(String studentNumber) {

        Student student = studentRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Major major = majorRepository.findById(student.getMajorId())
                .orElseThrow(() -> new RuntimeException("Major not found"));

        Faculty faculty = facultyRepository.findById(major.getFacultyId())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        return new StudentProfileResponse(
                student.getId(),
                student.getStudentNumber(),
                student.getFullName(),
                student.getEmail(),
                student.getPhone(),
                student.getDateOfBirth(),
                student.getAddress(),
                faculty.getName(),
                major.getName(),
                student.getAcademicStatus(),
                student.getEnrollmentYear()
        );
    }
}
