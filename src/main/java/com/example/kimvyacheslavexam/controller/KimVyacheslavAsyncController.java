package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.service.KimVyacheslavAsyncService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/async")
@RequiredArgsConstructor
public class KimVyacheslavAsyncController {

    private final KimVyacheslavAsyncService asyncService;

    @PostMapping("/report")
    public ResponseEntity<String> generateReport() {

        asyncService.generateLibraryReport();

        return ResponseEntity.ok(
                "Report generation started"
        );
    }

    @PostMapping("/notification")
    public ResponseEntity<String> sendNotification(
            @RequestParam String email
    ) {

        asyncService.sendBookNotification(email);

        return ResponseEntity.ok(
                "Notification process started"
        );
    }

    @PostMapping("/overdue-check")
    public ResponseEntity<String> checkOverdueBooks() {

        asyncService.checkOverdueBooks();

        return ResponseEntity.ok(
                "Overdue books check started"
        );
    }
}