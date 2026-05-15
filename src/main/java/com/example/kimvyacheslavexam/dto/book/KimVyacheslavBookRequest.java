package com.example.kimvyacheslavexam.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class KimVyacheslavBookRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "ISBN is required")
    private String isbn;

    @NotNull(message = "Published date is required")
    private LocalDate publishedDate;

    @NotNull(message = "Quantity is required")
    private Integer quantity;

    @NotNull(message = "Author id is required")
    private Long authorId;

    @NotNull(message = "Category id is required")
    private Long categoryId;
}