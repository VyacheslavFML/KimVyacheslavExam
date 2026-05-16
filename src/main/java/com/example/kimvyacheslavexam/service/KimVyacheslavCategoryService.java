package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryRequest;
import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryResponse;

import java.util.List;

public interface KimVyacheslavCategoryService {

    KimVyacheslavCategoryResponse createCategory(
            KimVyacheslavCategoryRequest request
    );

    List<KimVyacheslavCategoryResponse> getAllCategories();

    KimVyacheslavCategoryResponse getCategoryById(
            Long id
    );

    KimVyacheslavCategoryResponse updateCategory(
            Long id,
            KimVyacheslavCategoryRequest request
    );

    void deleteCategory(
            Long id
    );
}