package com.example.kimvyacheslavexam.mapper;

import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavBook;

import org.springframework.stereotype.Component;

@Component
public class KimVyacheslavBookMapper {

    public KimVyacheslavBookResponse toResponse(
            KimVyacheslavBook book
    ) {

        KimVyacheslavBookResponse response =
                new KimVyacheslavBookResponse();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setPublishedDate(book.getPublishedDate());
        response.setQuantity(book.getQuantity());

        response.setAuthorName(
                book.getAuthor().getName()
        );

        response.setCategoryName(
                book.getCategory().getName()
        );

        return response;
    }
}