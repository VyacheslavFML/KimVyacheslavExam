package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorRequest;
import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavAuthor;

import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.mapper.KimVyacheslavAuthorMapper;

import com.example.kimvyacheslavexam.repository.KimVyacheslavAuthorRepository;

import com.example.kimvyacheslavexam.service.KimVyacheslavAuthorService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KimVyacheslavAuthorServiceImpl
        implements KimVyacheslavAuthorService {

    private final KimVyacheslavAuthorRepository
            authorRepository;

    private final KimVyacheslavAuthorMapper
            authorMapper;

    @Override
    public KimVyacheslavAuthorResponse createAuthor(
            KimVyacheslavAuthorRequest request
    ) {

        KimVyacheslavAuthor author =
                authorMapper.toEntity(request);

        authorRepository.save(author);

        return authorMapper.toResponse(author);
    }

    @Override
    public List<KimVyacheslavAuthorResponse>
    getAllAuthors() {

        return authorRepository.findAll()
                .stream()
                .map(authorMapper::toResponse)
                .toList();
    }

    @Override
    public KimVyacheslavAuthorResponse getAuthorById(
            Long id
    ) {

        KimVyacheslavAuthor author =
                authorRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Author not found"
                                )
                        );

        return authorMapper.toResponse(author);
    }

    @Override
    public KimVyacheslavAuthorResponse updateAuthor(
            Long id,
            KimVyacheslavAuthorRequest request
    ) {

        KimVyacheslavAuthor author =
                authorRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Author not found"
                                )
                        );

        author.setName(request.getName());
        author.setCountry(request.getCountry());

        authorRepository.save(author);

        return authorMapper.toResponse(author);
    }

    @Override
    public void deleteAuthor(
            Long id
    ) {

        KimVyacheslavAuthor author =
                authorRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Author not found"
                                )
                        );

        authorRepository.delete(author);
    }
}