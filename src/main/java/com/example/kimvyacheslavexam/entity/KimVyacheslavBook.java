package com.example.kimvyacheslavexam.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "books")

@Getter
@Setter
public class KimVyacheslavBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String isbn;

    private LocalDate publishedDate;

    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private KimVyacheslavAuthor author;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private KimVyacheslavCategory category;

    @OneToMany(mappedBy = "book")
    private List<KimVyacheslavBorrowRecord> borrowRecords;
}