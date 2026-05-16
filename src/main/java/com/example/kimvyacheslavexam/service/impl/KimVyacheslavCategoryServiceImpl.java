package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryRequest;
import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavCategory;

import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.mapper.KimVyacheslavCategoryMapper;

import com.example.kimvyacheslavexam.repository.KimVyacheslavCategoryRepository;

import com.example.kimvyacheslavexam.service.KimVyacheslavCategoryService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KimVyacheslavCategoryServiceImpl
        implements KimVyacheslavCategoryService {

    private final KimVyacheslavCategoryRepository
            categoryRepository;

    private final KimVyacheslavCategoryMapper
            categoryMapper;

    @Override
    public KimVyacheslavCategoryResponse createCategory(
            KimVyacheslavCategoryRequest request
    ) {

        KimVyacheslavCategory category =
                categoryMapper.toEntity(request);

        categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    public List<KimVyacheslavCategoryResponse>
    getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Override
    public KimVyacheslavCategoryResponse getCategoryById(
            Long id
    ) {

        KimVyacheslavCategory category =
                categoryRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Category not found"
                                )
                        );

        return categoryMapper.toResponse(category);
    }

    @Override
    public KimVyacheslavCategoryResponse updateCategory(
            Long id,
            KimVyacheslavCategoryRequest request
    ) {

        KimVyacheslavCategory category =
                categoryRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Category not found"
                                )
                        );

        category.setName(request.getName());

        categoryRepository.save(category);

        return categoryMapper.toResponse(category);
    }

    @Override
    public void deleteCategory(
            Long id
    ) {

        KimVyacheslavCategory category =
                categoryRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Category not found"
                                )
                        );

        categoryRepository.delete(category);
    }
}