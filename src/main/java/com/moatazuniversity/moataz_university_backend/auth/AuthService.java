package com.moatazuniversity.moataz_university_backend.auth;

import com.moatazuniversity.moataz_university_backend.auth.dto.LoginRequest;
import com.moatazuniversity.moataz_university_backend.auth.dto.LoginResponse;
import com.moatazuniversity.moataz_university_backend.auth.dto.SignUpRequest;

import com.moatazuniversity.moataz_university_backend.entities.Student;
import com.moatazuniversity.moataz_university_backend.entities.StudentAccount;

import com.moatazuniversity.moataz_university_backend.repositories.StudentRepository;
import com.moatazuniversity.moataz_university_backend.repositories.StudentAccountRepository;
import com.moatazuniversity.moataz_university_backend.repositories.MajorRepository;

import com.moatazuniversity.moataz_university_backend.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final StudentAccountRepository studentAccountRepository;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final MajorRepository majorRepository;
    public AuthService(
            AuthenticationManager authenticationManager,
            StudentAccountRepository studentAccountRepository,
            StudentRepository studentRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
             MajorRepository majorRepository
    ) {
        this.authenticationManager = authenticationManager;
        this.studentAccountRepository = studentAccountRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.majorRepository = majorRepository;

    }

    // LOGIN
    @Transactional
    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.studentNumber(),
                                request.password()
                        )
                );

        StudentAccount account = studentAccountRepository
                .findByStudentNumber(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Student account not found")
                );

        account.setLastLoginAt(LocalDateTime.now());

        studentAccountRepository.save(account);

        String token = jwtService.generateToken(
                authentication.getName()
        );

        return new LoginResponse(
                token,
                "Bearer",
                authentication.getName(),
                account.getMustChangePassword()
        );
    }

    @Transactional
    public void signUp(SignUpRequest request) {
        if (studentRepository
                .findByStudentNumber(request.studentNumber())
                .isPresent()) {

            throw new RuntimeException("Student number already exists");
        }
        // 1. Check if student number already exists
        if (studentRepository
                .findByStudentNumber(request.studentNumber())
                .isPresent()) {

            throw new RuntimeException("Student number already exists");
        }
        if (!majorRepository.existsById(request.majorId())) {
            throw new RuntimeException("Major not found");
        }
        // 2. Create new student
        Student student = new Student();

        student.setStudentNumber(request.studentNumber());
        student.setFullName(request.fullName());
        student.setEmail(request.email());
        student.setPhone(request.phone());
        student.setDateOfBirth(request.dateOfBirth());
        student.setAddress(request.address());
        student.setAcademicStatus(request.academicStatus());
        student.setEnrollmentYear(request.enrollmentYear());
        student.setMajorId(request.majorId());

        // 3. Save student
        Student savedStudent = studentRepository.save(student);

        // 4. Create student account
        StudentAccount account = new StudentAccount();

        account.setStudentId(savedStudent.getId());

        account.setPasswordHash(
                passwordEncoder.encode(request.password())
        );

        account.setEnabled(true);
        account.setMustChangePassword(false);

        // 5. Save account
        studentAccountRepository.save(account);
    }
}