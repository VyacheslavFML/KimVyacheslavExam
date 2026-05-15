package com.example.kimvyacheslavexam.repository;

import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KimVyacheslavUserRepository
        extends JpaRepository<KimVyacheslavUser, Long> {

    Optional<KimVyacheslavUser> findByEmail(String email);

    boolean existsByEmail(String email);
}