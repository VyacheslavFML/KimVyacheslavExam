package com.example.kimvyacheslavexam.dto.author;

import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KimVyacheslavAuthorRequest {
    @NotBlank(message = "Author name is required")
    private String name;

    private String country;
}