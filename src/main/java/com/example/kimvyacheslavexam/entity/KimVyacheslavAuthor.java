package com.example.kimvyacheslavexam.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "authors")

@Getter
@Setter
public class KimVyacheslavAuthor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String country;

    @OneToMany(mappedBy = "author")
    private List<KimVyacheslavBook> books;
}