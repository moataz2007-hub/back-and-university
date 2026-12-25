package com.moatazuniversity.moataz_university_backend.auth;

import com.moatazuniversity.moataz_university_backend.auth.dto.LoginRequest;
import com.moatazuniversity.moataz_university_backend.auth.dto.LoginResponse;
import com.moatazuniversity.moataz_university_backend.auth.dto.SignUpRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import org.springframework.security.core.AuthenticationException;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request
    ) {
        try {
            LoginResponse response = authService.login(request);

            return ResponseEntity.ok(response);

        } catch (AuthenticationException exception) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message",
                            "Student number or password is incorrect"
                    ));
        }
    }
    @PostMapping("/signup")
    public ResponseEntity<?> signUp(
            @RequestBody SignUpRequest request
    ) {
        authService.signUp(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "Student account created successfully"
                ));
    }
}