 package com.moatazuniversity.moataz_university_backend.student.registration;

import com.moatazuniversity.moataz_university_backend.entities.Enrollment;
import com.moatazuniversity.moataz_university_backend.entities.Section;
import com.moatazuniversity.moataz_university_backend.entities.Student;

import com.moatazuniversity.moataz_university_backend.repositories.EnrollmentRepository;
import com.moatazuniversity.moataz_university_backend.repositories.MajorCourseRepository;
import com.moatazuniversity.moataz_university_backend.repositories.SectionRepository;
import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;

import com.moatazuniversity.moataz_university_backend.student.registration.dto.AvailableSectionResponse;
import com.moatazuniversity.moataz_university_backend.student.registration.dto.CourseRegistrationResponse;
import com.moatazuniversity.moataz_university_backend.student.registration.websocket.SectionSeatsChangedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;

@Service
public class CourseRegistrationService {

    private static final int MAX_CREDIT_HOURS = 18;

    private final StudentRepository studentRepository;
    private final SectionRepository sectionRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final MajorCourseRepository majorCourseRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public CourseRegistrationService(
            StudentRepository studentRepository,
            SectionRepository sectionRepository,
            EnrollmentRepository enrollmentRepository,
            MajorCourseRepository majorCourseRepository,
            SimpMessagingTemplate messagingTemplate,
            ApplicationEventPublisher eventPublisher
    ) {

        this.studentRepository = studentRepository;
        this.sectionRepository = sectionRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.majorCourseRepository = majorCourseRepository;
        this.messagingTemplate = messagingTemplate;
        this.eventPublisher = eventPublisher;
    }

    // Get available sections related to student's major
    public CourseRegistrationResponse getAvailableSections(String username) {

        Student student = studentRepository.findByStudentNumber(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        List<AvailableSectionResponse> availableCourses =
                sectionRepository.findSectionsByMajorId(student.getMajorId());

        CourseRegistrationResponse response = new CourseRegistrationResponse();

        response.setAvailableCourses(availableCourses);

        // مؤقتاً، نضع القيم الافتراضية إلى أن نربطها باستعلام التسجيلات
        response.setRegisteredCourses(0);
        response.setTotalCreditHours(0);

        return response;
    }

    @Transactional
    public void register(String username, Long sectionId) {

        Student student = studentRepository.findByStudentNumber(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Section not found"
                ));

       /* boolean courseBelongsToMajor =
                majorCourseRepository.existsByMajorIdAndCourseId(
                        student.getMajorId(),
                        section.getCourseId()
                );

        if (!courseBelongsToMajor) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This course does not belong to your major"
            );
        }*/

        boolean alreadyRegistered =
                enrollmentRepository.existsByStudentIdAndSectionId(
                        student.getId(),
                        sectionId
                );

        if (alreadyRegistered) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "DUPLICATE_REGISTRATION"
            );
        }

        // Check student's credit hours
        int currentHours = enrollmentRepository.sumCreditHours(
                student.getId(),
                section.getSemesterId()
        );

        int newHours = sectionRepository.findCreditHoursBySectionId(sectionId);

        if (currentHours + newHours > MAX_CREDIT_HOURS) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You cannot register more than 18 credit hours. Current hours: "
                            + currentHours
                            + ", new course hours: "
                            + newHours
            );
        }

        // Reserve section seat
        int updated = sectionRepository.incrementIfAvailable(sectionId);

        if (updated == 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This section is full"
            );
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(student.getId());
        enrollment.setSectionId(sectionId);
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setStatus("Registered");

        enrollmentRepository.save(enrollment);
        eventPublisher.publishEvent(
                new SectionSeatsChangedEvent(sectionId)
        );
    }

    @Transactional
    public void cancel(String username, Long sectionId) {

        Student student = studentRepository.findByStudentNumber(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));

        Enrollment enrollment = enrollmentRepository
                .findByStudentIdAndSectionId(student.getId(), sectionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Enrollment not found"
                ));

        enrollmentRepository.delete(enrollment);
        sectionRepository.decrement(sectionId);
        eventPublisher.publishEvent(
                new SectionSeatsChangedEvent(sectionId)
        );
    }
}
