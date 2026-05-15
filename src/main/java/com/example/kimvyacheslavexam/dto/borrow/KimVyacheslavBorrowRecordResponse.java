package com.example.kimvyacheslavexam.dto.borrow;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class KimVyacheslavBorrowRecordResponse {

    private Long id;

    private String userName;

    private String bookTitle;

    private LocalDate borrowDate;

    private LocalDate returnDate;

    private Boolean returned;
}