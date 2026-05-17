package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavAuthResponse;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavLoginRequest;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavRegisterRequest;

import com.example.kimvyacheslavexam.service.KimVyacheslavAuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController

@Tag(
        name = "Authentication",
        description = "Authentication APIs"
)

@RequestMapping("/api/auth")

@RequiredArgsConstructor
public class KimVyacheslavAuthController {

    private final KimVyacheslavAuthService
            authService;

    @Operation(
            summary = "Register new user"
    )
    @PostMapping("/register")
    public ResponseEntity<KimVyacheslavAuthResponse>
    register(
            @Valid
            @RequestBody
            KimVyacheslavRegisterRequest request
    ) {

        return ResponseEntity.ok(

                authService.register(request)
        );
    }

    @Operation(
            summary = "Login user"
    )
    @PostMapping("/login")
    public ResponseEntity<KimVyacheslavAuthResponse>
    login(
            @Valid
            @RequestBody
            KimVyacheslavLoginRequest request
    ) {

        return ResponseEntity.ok(

                authService.login(request)
        );
    }
}