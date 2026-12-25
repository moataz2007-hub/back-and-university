package com.moatazuniversity.moataz_university_backend.student.mycourses;

import com.moatazuniversity.moataz_university_backend.entities.Student;
import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;
import com.moatazuniversity.moataz_university_backend.repositories.RegisteredCourseRepository;
import com.moatazuniversity.moataz_university_backend.repositories.ClassScheduleRepository;
import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.StudentMyCoursesResponse;
import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.RegisteredCourseResponse;
import com.moatazuniversity.moataz_university_backend.student.mycourses.dto.ClassScheduleResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentMyCoursesServices {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RegisteredCourseRepository registeredCourseRepository;

    @Autowired
    private ClassScheduleRepository classScheduleRepository;

    public StudentMyCoursesResponse getMyCourses(@AuthenticationPrincipal String username) {

        Student student = studentRepository.findByStudentNumber(username) .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Student not found"));

        List<RegisteredCourseResponse> courses =
                registeredCourseRepository.getRegisteredCourses(student.getId())
                        .stream()
                        .map(course -> {

                            List<ClassScheduleResponse> schedules =
                                    classScheduleRepository.findBySectionId(course.sectionId())
                                            .stream()
                                            .map(schedule -> new ClassScheduleResponse(
                                                    schedule.getDay(),
                                                    schedule.getStartTime(),
                                                    schedule.getEndTime(),
                                                    schedule.getRoom()
                                            ))
                                            .toList();

                            return new RegisteredCourseResponse(
                                    course.enrollmentId(),
                                    course.sectionId(),
                                    course.courseCode(),
                                    course.courseName(),
                                    course.creditHours(),
                                    course.sectionNumber(),
                                    course.instructorName(),
                                    course.status(),
                                    schedules
                            );
                        })
                        .toList();

        return new StudentMyCoursesResponse(
                student.getId(),
                student.getStudentNumber(),
                student.getFullName(),
                courses
        );
    }
}