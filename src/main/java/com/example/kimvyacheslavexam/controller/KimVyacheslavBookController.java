package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookFilterRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookRequest;
import com.example.kimvyacheslavexam.dto.book.KimVyacheslavBookResponse;

import com.example.kimvyacheslavexam.service.KimVyacheslavBookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/books")

@RequiredArgsConstructor

@Tag(
        name = "Books",
        description = "Book management APIs"
)
public class KimVyacheslavBookController {

    private final KimVyacheslavBookService
            bookService;



    @Operation(
            summary = "Create new book"
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully"
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden"
            )
    })

    @PostMapping
    public ResponseEntity<KimVyacheslavBookResponse>
    createBook(
            @Valid
            @RequestBody
            KimVyacheslavBookRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        bookService.createBook(request)
                );
    }



    @Operation(
            summary = "Get all books with pagination and filtering"
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })

    @GetMapping
    public ResponseEntity<Page<KimVyacheslavBookResponse>>
    getAllBooks(

            @RequestParam(
                    defaultValue = "0"
            )
            Integer page,

            @RequestParam(
                    defaultValue = "5"
            )
            Integer size,

            @RequestParam(
                    required = false
            )
            String keyword,

            @RequestParam(
                    required = false
            )
            Long categoryId,

            @RequestParam(
                    defaultValue = "title"
            )
            String sortBy,

            @RequestParam(
                    defaultValue = "asc"
            )
            String direction
    ) {

        KimVyacheslavBookFilterRequest filter =
                new KimVyacheslavBookFilterRequest();

        filter.setPage(page);
        filter.setSize(size);
        filter.setKeyword(keyword);
        filter.setCategoryId(categoryId);
        filter.setSortBy(sortBy);
        filter.setDirection(direction);

        return ResponseEntity.ok(
                bookService.getAllBooks(filter)
        );
    }



    @Operation(
            summary = "Get book by id"
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Book found successfully"
            ),

            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            ),

            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized"
            )
    })

    @GetMapping("/{id}")
    public ResponseEntity<KimVyacheslavBookResponse>
    getBookById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                bookService.getBookById(id)
        );
    }



    @Operation(
            summary = "Update book"
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Book updated successfully"
            ),

            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            ),

            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden"
            )
    })

    @PutMapping("/{id}")
    public ResponseEntity<KimVyacheslavBookResponse>
    updateBook(

            @PathVariable Long id,

            @Valid
            @RequestBody
            KimVyacheslavBookRequest request
    ) {

        return ResponseEntity.ok(
                bookService.updateBook(id, request)
        );
    }



    @Operation(
            summary = "Delete book"
    )

    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "204",
                    description = "Book deleted successfully"
            ),

            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            ),

            @ApiResponse(
                    responseCode = "403",
                    description = "Forbidden"
            )
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteBook(
            @PathVariable Long id
    ) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
}