package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookFilterRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookResponse;

import org.springframework.data.domain.Page;

public interface KimVyacheslavBookService {

    KimVyacheslavBookResponse createBook(
            KimVyacheslavBookRequest request
    );

    Page<KimVyacheslavBookResponse> getAllBooks(
            KimVyacheslavBookFilterRequest filter
    );

    KimVyacheslavBookResponse getBookById(
            Long id
    );

    KimVyacheslavBookResponse updateBook(
            Long id,
            KimVyacheslavBookRequest request
    );

    void deleteBook(
            Long id
    );
}