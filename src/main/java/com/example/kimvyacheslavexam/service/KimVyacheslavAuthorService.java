package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorRequest;
import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorResponse;

import java.util.List;

public interface KimVyacheslavAuthorService {

    KimVyacheslavAuthorResponse createAuthor(
            KimVyacheslavAuthorRequest request
    );

    List<KimVyacheslavAuthorResponse> getAllAuthors();

    KimVyacheslavAuthorResponse getAuthorById(
            Long id
    );

    KimVyacheslavAuthorResponse updateAuthor(
            Long id,
            KimVyacheslavAuthorRequest request
    );

    void deleteAuthor(
            Long id
    );
}