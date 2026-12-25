package com.moatazuniversity.moataz_university_backend.security;

import com.moatazuniversity.moataz_university_backend.entities.StudentAccount;
import com.moatazuniversity.moataz_university_backend.repositories.StudentAccountRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class StudentDetailsService implements UserDetailsService {

    @Autowired
    private StudentAccountRepository studentAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String studentNumber) {

        StudentAccount account = studentAccountRepository
                .findByStudentNumber(studentNumber)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Student account not found")
                );

        return User.withUsername(studentNumber)
                .password(account.getPasswordHash())
                .authorities(Collections.emptyList())
                .disabled(!Boolean.TRUE.equals(account.getEnabled()))
                .build();
    }
}