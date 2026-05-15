package com.example.kimvyacheslavexam.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "users")

@Getter
@Setter
public class KimVyacheslavUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private KimVyacheslavRole role;

    @OneToMany(mappedBy = "user")
    private List<KimVyacheslavBorrowRecord> borrowRecords;
}