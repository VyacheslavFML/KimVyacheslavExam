package com.example.kimvyacheslavexam.exception;

public class KimVyacheslavUnauthorizedException
        extends RuntimeException {

    public KimVyacheslavUnauthorizedException(
            String message
    ) {
        super(message);
    }
}