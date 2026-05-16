package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.service.KimVyacheslavAsyncService;

import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class KimVyacheslavAsyncServiceImpl
        implements KimVyacheslavAsyncService {

    @Override
    @Async
    public CompletableFuture<String> generateLibraryReport() {

        log.info("START generating library report");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info("FINISH generating library report");

        return CompletableFuture.completedFuture(
                "Library report generated"
        );
    }

    @Override
    @Async
    public CompletableFuture<String> sendBookNotification(
            String email
    ) {

        log.info(
                "START sending notification to {}",
                email
        );

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info(
                "FINISH sending notification to {}",
                email
        );

        return CompletableFuture.completedFuture(
                "Notification sent"
        );
    }

    @Override
    @Async
    public CompletableFuture<String> checkOverdueBooks() {

        log.info("START checking overdue books");

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info("FINISH checking overdue books");

        return CompletableFuture.completedFuture(
                "Overdue books checked"
        );
    }

    @Override
    @Async
    public CompletableFuture<Void> processUploadedFile(
            String fileName
    ) {

        log.info(
                "START processing uploaded file {}",
                fileName
        );

        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info(
                "FINISH processing uploaded file {}",
                fileName
        );

        return CompletableFuture.completedFuture(null);
    }
    @Override
    @Async
    public CompletableFuture<Void> processBorrowNotification(
            String userName,
            String bookTitle
    ) {

        log.info(
                "START borrow notification for user {} and book {}",
                userName,
                bookTitle
        );

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info(
                "FINISH borrow notification for user {}",
                userName
        );

        return CompletableFuture.completedFuture(null);
    }

    @Override
    @Async
    public CompletableFuture<Void> sendWelcomeNotification(
            String email
    ) {

        log.info(
                "START welcome notification for {}",
                email
        );

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        log.info(
                "FINISH welcome notification for {}",
                email
        );

        return CompletableFuture.completedFuture(null);
    }
}
