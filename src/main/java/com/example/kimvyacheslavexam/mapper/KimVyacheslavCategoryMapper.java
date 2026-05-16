package com.example.kimvyacheslavexam.mapper;

import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryRequest;
import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavCategory;

import org.springframework.stereotype.Component;

@Component
public class KimVyacheslavCategoryMapper {

    public KimVyacheslavCategory toEntity(
            KimVyacheslavCategoryRequest request
    ) {

        KimVyacheslavCategory category =
                new KimVyacheslavCategory();

        category.setName(request.getName());

        return category;
    }

    public KimVyacheslavCategoryResponse toResponse(
            KimVyacheslavCategory category
    ) {

        KimVyacheslavCategoryResponse response =
                new KimVyacheslavCategoryResponse();

        response.setId(category.getId());
        response.setName(category.getName());

        return response;
    }
}