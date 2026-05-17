package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorRequest;
import com.example.kimvyacheslavexam.dto.author.KimVyacheslavAuthorResponse;

import com.example.kimvyacheslavexam.service.KimVyacheslavAuthorService;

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
        name = "Authors",
        description = "Author management APIs"
)

@RequestMapping("/api/authors")

@RequiredArgsConstructor
public class KimVyacheslavAuthorController {

    private final KimVyacheslavAuthorService
            authorService;

    @Operation(
            summary = "Create new author"
    )
    @PostMapping
    public ResponseEntity<KimVyacheslavAuthorResponse>
    createAuthor(
            @Valid
            @RequestBody
            KimVyacheslavAuthorRequest request
    ) {

        return new ResponseEntity<>(

                authorService.createAuthor(request),

                HttpStatus.CREATED
        );
    }

    @Operation(
            summary = "Get all authors"
    )
    @GetMapping
    public ResponseEntity<List<KimVyacheslavAuthorResponse>>
    getAllAuthors() {

        return ResponseEntity.ok(

                authorService.getAllAuthors()
        );
    }

    @Operation(
            summary = "Get author by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<KimVyacheslavAuthorResponse>
    getAuthorById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                authorService.getAuthorById(id)
        );
    }

    @Operation(
            summary = "Update author"
    )
    @PutMapping("/{id}")
    public ResponseEntity<KimVyacheslavAuthorResponse>
    updateAuthor(
            @PathVariable Long id,

            @Valid
            @RequestBody
            KimVyacheslavAuthorRequest request
    ) {

        return ResponseEntity.ok(

                authorService.updateAuthor(
                        id,
                        request
                )
        );
    }

    @Operation(
            summary = "Delete author"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteAuthor(
            @PathVariable Long id
    ) {

        authorService.deleteAuthor(id);

        return ResponseEntity.ok(
                "Author deleted successfully"
        );
    }
}