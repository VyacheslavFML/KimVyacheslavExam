package com.example.kimvyacheslavexam.dto.book;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class KimVyacheslavBookResponse {

    private Long id;

    private String title;

    private String isbn;

    private LocalDate publishedDate;

    private Integer quantity;

    private String authorName;

    private String categoryName;
}