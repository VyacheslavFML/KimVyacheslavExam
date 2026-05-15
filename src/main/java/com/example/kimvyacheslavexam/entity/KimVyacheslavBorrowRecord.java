package com.example.kimvyacheslavexam.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "borrow_records")

@Getter
@Setter
public class KimVyacheslavBorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate borrowDate;

    private LocalDate returnDate;

    private Boolean returned;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private KimVyacheslavUser user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private KimVyacheslavBook book;
}