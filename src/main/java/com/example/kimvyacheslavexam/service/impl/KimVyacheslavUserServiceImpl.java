package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.user.KimVyacheslavUserResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.mapper.KimVyacheslavUserMapper;

import com.example.kimvyacheslavexam.repository.KimVyacheslavUserRepository;

import com.example.kimvyacheslavexam.service.KimVyacheslavUserService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KimVyacheslavUserServiceImpl
        implements KimVyacheslavUserService {

    private final KimVyacheslavUserRepository
            userRepository;

    private final KimVyacheslavUserMapper
            userMapper;

    @Override
    public List<KimVyacheslavUserResponse>
    getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public KimVyacheslavUserResponse
    getUserById(Long id) {

        KimVyacheslavUser user =
                userRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "User not found"
                                )
                        );

        return userMapper.toResponse(user);
    }
}