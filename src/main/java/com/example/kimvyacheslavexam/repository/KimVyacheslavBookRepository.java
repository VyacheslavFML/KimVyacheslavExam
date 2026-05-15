package com.example.kimvyacheslavexam.repository;

import com.example.kimvyacheslavexam.entity.KimVyacheslavBook;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;

public interface KimVyacheslavBookRepository
        extends JpaRepository<KimVyacheslavBook, Long> {

    Page<KimVyacheslavBook>
    findByTitleContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );

    Page<KimVyacheslavBook>
    findByCategory_Id(
            Long categoryId,
            Pageable pageable
    );

    Page<KimVyacheslavBook>
    findByTitleContainingIgnoreCaseAndCategory_Id(
            String keyword,
            Long categoryId,
            Pageable pageable
    );
}