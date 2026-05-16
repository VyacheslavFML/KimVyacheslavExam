package com.example.kimvyacheslavexam.service;

import java.util.concurrent.CompletableFuture;

public interface KimVyacheslavAsyncService {

    CompletableFuture<String> generateLibraryReport();

    CompletableFuture<String> sendBookNotification(
            String email
    );

    CompletableFuture<String> checkOverdueBooks();

    CompletableFuture<Void> processUploadedFile(
            String fileName
    );

    CompletableFuture<Void> processBorrowNotification(
            String userName,
            String bookTitle
    );

    CompletableFuture<Void> sendWelcomeNotification(
            String email
    );
}