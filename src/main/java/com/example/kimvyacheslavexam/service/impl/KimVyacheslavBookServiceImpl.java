package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookFilterRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavAuthor;
import com.example.kimvyacheslavexam.entity.KimVyacheslavBook;
import com.example.kimvyacheslavexam.entity.KimVyacheslavCategory;

import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.mapper.KimVyacheslavBookMapper;

import com.example.kimvyacheslavexam.repository.KimVyacheslavAuthorRepository;
import com.example.kimvyacheslavexam.repository.KimVyacheslavBookRepository;
import com.example.kimvyacheslavexam.repository.KimVyacheslavCategoryRepository;

import com.example.kimvyacheslavexam.service.KimVyacheslavBookService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KimVyacheslavBookServiceImpl
        implements KimVyacheslavBookService {

    private final KimVyacheslavBookRepository
            bookRepository;

    private final KimVyacheslavAuthorRepository
            authorRepository;

    private final KimVyacheslavCategoryRepository
            categoryRepository;

    private final KimVyacheslavBookMapper
            bookMapper;

    @Override
    public KimVyacheslavBookResponse createBook(
            KimVyacheslavBookRequest request
    ) {

        KimVyacheslavAuthor author =
                authorRepository.findById(
                        request.getAuthorId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "Author not found"
                        )
                );

        KimVyacheslavCategory category =
                categoryRepository.findById(
                        request.getCategoryId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "Category not found"
                        )
                );

        KimVyacheslavBook book =
                new KimVyacheslavBook();

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setPublishedDate(
                request.getPublishedDate()
        );
        book.setQuantity(request.getQuantity());

        book.setAuthor(author);
        book.setCategory(category);

        bookRepository.save(book);

        return bookMapper.toResponse(book);
    }

    @Override
    public Page<KimVyacheslavBookResponse>
    getAllBooks(
            KimVyacheslavBookFilterRequest filter
    ) {

        Sort sort = Sort.by(
                Sort.Direction.fromString(
                        filter.getDirection()
                ),
                filter.getSortBy()
        );

        Pageable pageable =
                PageRequest.of(
                        filter.getPage(),
                        filter.getSize(),
                        sort
                );

        Page<KimVyacheslavBook> books;

        boolean hasKeyword =
                filter.getKeyword() != null
                        && !filter.getKeyword().isBlank();

        boolean hasCategory =
                filter.getCategoryId() != null;

        if (hasKeyword && hasCategory) {

            books =
                    bookRepository
                            .findByTitleContainingIgnoreCaseAndCategory_Id(
                                    filter.getKeyword(),
                                    filter.getCategoryId(),
                                    pageable
                            );

        } else if (hasKeyword) {

            books =
                    bookRepository
                            .findByTitleContainingIgnoreCase(
                                    filter.getKeyword(),
                                    pageable
                            );

        } else if (hasCategory) {

            books =
                    bookRepository
                            .findByCategory_Id(
                                    filter.getCategoryId(),
                                    pageable
                            );

        } else {

            books =
                    bookRepository.findAll(
                            pageable
                    );
        }

        return books.map(
                bookMapper::toResponse
        );
    }

    @Override
    public KimVyacheslavBookResponse getBookById(
            Long id
    ) {

        KimVyacheslavBook book =
                bookRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Book not found"
                                )
                        );

        return bookMapper.toResponse(book);
    }

    @Override
    public KimVyacheslavBookResponse updateBook(
            Long id,
            KimVyacheslavBookRequest request
    ) {

        KimVyacheslavBook book =
                bookRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Book not found"
                                )
                        );

        KimVyacheslavAuthor author =
                authorRepository.findById(
                        request.getAuthorId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "Author not found"
                        )
                );

        KimVyacheslavCategory category =
                categoryRepository.findById(
                        request.getCategoryId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "Category not found"
                        )
                );

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setPublishedDate(
                request.getPublishedDate()
        );
        book.setQuantity(request.getQuantity());

        book.setAuthor(author);
        book.setCategory(category);

        bookRepository.save(book);

        return bookMapper.toResponse(book);
    }

    @Override
    public void deleteBook(
            Long id
    ) {

        KimVyacheslavBook book =
                bookRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Book not found"
                                )
                        );

        bookRepository.delete(book);
    }
}