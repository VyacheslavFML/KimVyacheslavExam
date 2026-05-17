package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordRequest;
import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordResponse;

import com.example.kimvyacheslavexam.service.KimVyacheslavBorrowRecordService;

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
        name = "Borrow Records",
        description = "Borrow and return books APIs"
)

@RequestMapping("/api/borrow-records")

@RequiredArgsConstructor
public class KimVyacheslavBorrowRecordController {

    private final KimVyacheslavBorrowRecordService
            borrowRecordService;

    @Operation(
            summary = "Borrow book"
    )
    @PostMapping
    public ResponseEntity<KimVyacheslavBorrowRecordResponse>
    borrowBook(
            @Valid
            @RequestBody
            KimVyacheslavBorrowRecordRequest request
    ) {

        return new ResponseEntity<>(

                borrowRecordService.borrowBook(request),

                HttpStatus.CREATED
        );
    }

    @Operation(
            summary = "Return borrowed book"
    )
    @PutMapping("/{id}/return")
    public ResponseEntity<KimVyacheslavBorrowRecordResponse>
    returnBook(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                borrowRecordService.returnBook(id)
        );
    }

    @Operation(
            summary = "Get all borrow records"
    )
    @GetMapping
    public ResponseEntity<
            List<KimVyacheslavBorrowRecordResponse>
            >
    getAllBorrowRecords() {

        return ResponseEntity.ok(

                borrowRecordService
                        .getAllBorrowRecords()
        );
    }
}