package com.example.kimvyacheslavexam.dto.category;

import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KimVyacheslavCategoryRequest {

    @NotBlank(message = "Category name is required")
    private String name;
}