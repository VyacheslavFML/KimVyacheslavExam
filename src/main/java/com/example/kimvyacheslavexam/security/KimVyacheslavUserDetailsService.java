package com.example.kimvyacheslavexam.security;

import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import com.example.kimvyacheslavexam.repository.KimVyacheslavUserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KimVyacheslavUserDetailsService
        implements UserDetailsService {

    private final KimVyacheslavUserRepository
            userRepository;

    @Override
    public UserDetails loadUserByUsername(
            String email
    ) throws UsernameNotFoundException {

        KimVyacheslavUser user =
                userRepository.findByEmail(email)
                        .orElseThrow(() ->
                                new UsernameNotFoundException(
                                        "User not found"
                                )
                        );

        return new KimVyacheslavCustomUserDetails(
                user
        );
    }
}