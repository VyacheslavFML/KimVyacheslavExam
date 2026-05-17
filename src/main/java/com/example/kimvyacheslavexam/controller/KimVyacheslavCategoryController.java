package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryRequest;
import com.example.kimvyacheslavexam.dto.category.KimVyacheslavCategoryResponse;

import com.example.kimvyacheslavexam.service.KimVyacheslavCategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@Tag(
        name = "Categories",
        description = "Category management APIs"
)

@RequestMapping("/api/categories")

@RequiredArgsConstructor
public class KimVyacheslavCategoryController {

    private final KimVyacheslavCategoryService
            categoryService;

    @Operation(
            summary = "Create new category"
    )
    @PostMapping
    public ResponseEntity<KimVyacheslavCategoryResponse>
    createCategory(
            @Valid
            @RequestBody
            KimVyacheslavCategoryRequest request
    ) {

        return new ResponseEntity<>(

                categoryService.createCategory(request),

                HttpStatus.CREATED
        );
    }

    @Operation(
            summary = "Get all categories"
    )
    @GetMapping
    public ResponseEntity<List<KimVyacheslavCategoryResponse>>
    getAllCategories() {

        return ResponseEntity.ok(

                categoryService.getAllCategories()
        );
    }

    @Operation(
            summary = "Get category by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<KimVyacheslavCategoryResponse>
    getCategoryById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                categoryService.getCategoryById(id)
        );
    }

    @Operation(
            summary = "Update category"
    )
    @PutMapping("/{id}")
    public ResponseEntity<KimVyacheslavCategoryResponse>
    updateCategory(
            @PathVariable Long id,

            @Valid
            @RequestBody
            KimVyacheslavCategoryRequest request
    ) {

        return ResponseEntity.ok(

                categoryService.updateCategory(
                        id,
                        request
                )
        );
    }

    @Operation(
            summary = "Delete category"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteCategory(
            @PathVariable Long id
    ) {

        categoryService.deleteCategory(id);

        return ResponseEntity.ok(
                "Category deleted successfully"
        );
    }
}