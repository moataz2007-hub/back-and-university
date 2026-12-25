
package com.moatazuniversity.moataz_university_backend.student.dashboard;

import com.moatazuniversity.moataz_university_backend.entities.Student;
import com.moatazuniversity.moataz_university_backend.entities.Major;
import com.moatazuniversity.moataz_university_backend.entities.Faculty;

import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;
import com.moatazuniversity.moataz_university_backend.repositories.MajorRepository;
import com.moatazuniversity.moataz_university_backend.repositories.FacultyRepository;
import com.moatazuniversity.moataz_university_backend.repositories.RegisteredCourseRepository;

import com.moatazuniversity.moataz_university_backend.student.dashboard.dto.StudentDashboardResponse;
import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.RegisteredCourseResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentDashboardService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private MajorRepository majorRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private RegisteredCourseRepository registeredCourseRepository;

    public StudentDashboardResponse getDashboard() {

        Student student = studentRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No student found"));

        Major major = majorRepository.findById(student.getMajorId())
                .orElseThrow(() -> new RuntimeException("Major not found"));

        Faculty faculty = facultyRepository.findById(major.getFacultyId())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        Integer registeredHours =
                studentRepository.getRegisteredHours(student.getId());

        List<RegisteredCourseResponse> registeredCourses =
                registeredCourseRepository.getRegisteredCourses(student.getId());

        return new StudentDashboardResponse(
                student.getId(),
                student.getStudentNumber(),
                student.getFullName(),
                student.getEmail(),
                student.getPhone(),
                student.getDateOfBirth(),
                student.getAddress(),
                student.getAcademicStatus(),
                student.getEnrollmentYear(),
                major.getName(),
                faculty.getName(),
                registeredHours,
                registeredCourses
        );
    }
}
