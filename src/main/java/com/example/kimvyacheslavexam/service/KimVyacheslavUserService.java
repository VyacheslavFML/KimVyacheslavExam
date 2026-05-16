package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.user.KimVyacheslavUserResponse;

import java.util.List;

public interface KimVyacheslavUserService {

    List<KimVyacheslavUserResponse>
    getAllUsers();

    KimVyacheslavUserResponse
    getUserById(Long id);
}