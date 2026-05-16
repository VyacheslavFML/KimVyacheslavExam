package com.example.kimvyacheslavexam.mapper;

import com.example.kimvyacheslavexam.dto.user.KimVyacheslavUserResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import org.springframework.stereotype.Component;

@Component
public class KimVyacheslavUserMapper {

    public KimVyacheslavUserResponse toResponse(
            KimVyacheslavUser user
    ) {

        KimVyacheslavUserResponse response =
                new KimVyacheslavUserResponse();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().name());

        return response;
    }
}