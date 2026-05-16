package com.example.kimvyacheslavexam.mapper;

import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorRequest;
import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavAuthor;

import org.springframework.stereotype.Component;

@Component
public class KimVyacheslavAuthorMapper {

    public KimVyacheslavAuthor toEntity(
            KimVyacheslavAuthorRequest request
    ) {

        KimVyacheslavAuthor author =
                new KimVyacheslavAuthor();

        author.setName(request.getName());
        author.setCountry(request.getCountry());

        return author;
    }

    public KimVyacheslavAuthorResponse toResponse(
            KimVyacheslavAuthor author
    ) {

        KimVyacheslavAuthorResponse response =
                new KimVyacheslavAuthorResponse();

        response.setId(author.getId());
        response.setName(author.getName());
        response.setCountry(author.getCountry());

        return response;
    }
}