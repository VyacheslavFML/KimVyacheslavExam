package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavAuthResponse;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavLoginRequest;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavRegisterRequest;

import com.example.kimvyacheslavexam.entity.KimVyacheslavRole;
import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import com.example.kimvyacheslavexam.exception.KimVyacheslavBadRequestException;

import com.example.kimvyacheslavexam.repository.KimVyacheslavUserRepository;

import com.example.kimvyacheslavexam.security.KimVyacheslavJwtUtil;

import com.example.kimvyacheslavexam.service.KimVyacheslavAsyncService;
import com.example.kimvyacheslavexam.service.KimVyacheslavAuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KimVyacheslavAuthServiceImpl
        implements KimVyacheslavAuthService {

    private final KimVyacheslavUserRepository
            userRepository;

    private final PasswordEncoder
            passwordEncoder;

    private final KimVyacheslavJwtUtil
            jwtUtil;

    private final AuthenticationManager
            authenticationManager;

    private final KimVyacheslavAsyncService
            asyncService;

    @Override
    public KimVyacheslavAuthResponse register(
            KimVyacheslavRegisterRequest request
    ) {

        if (userRepository.existsByEmail(
                request.getEmail()
        )) {

            throw new KimVyacheslavBadRequestException(
                    "Email already exists"
            );
        }

        KimVyacheslavUser user =
                new KimVyacheslavUser();

        user.setFullName(
                request.getFullName()
        );

        user.setEmail(
                request.getEmail()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole(
                KimVyacheslavRole.USER
        );

        userRepository.save(user);

        asyncService.sendWelcomeNotification(
                user.getEmail()
        );

        String token =
                jwtUtil.generateToken(
                        user.getEmail()
                );

        return new KimVyacheslavAuthResponse(
                token
        );
    }

    @Override
    public KimVyacheslavAuthResponse login(
            KimVyacheslavLoginRequest request
    ) {

        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getEmail(),

                        request.getPassword()
                )
        );

        String token =
                jwtUtil.generateToken(
                        request.getEmail()
                );

        return new KimVyacheslavAuthResponse(
                token
        );
    }
}