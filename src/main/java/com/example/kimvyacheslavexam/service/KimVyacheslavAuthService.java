package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavAuthResponse;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavLoginRequest;
import com.example.kimvyacheslavexam.dto.auth.KimVyacheslavRegisterRequest;

public interface KimVyacheslavAuthService {

    KimVyacheslavAuthResponse register(
            KimVyacheslavRegisterRequest request
    );

    KimVyacheslavAuthResponse login(
            KimVyacheslavLoginRequest request
    );
}