package com.example.kimvyacheslavexam.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
public class KimVyacheslavRequestLoggingFilter
        extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain

    ) throws ServletException, IOException {

        long startTime =
                System.currentTimeMillis();

        log.info(
                "Incoming Request -> {} {}",
                request.getMethod(),
                request.getRequestURI()
        );

        filterChain.doFilter(
                request,
                response
        );

        long duration =
                System.currentTimeMillis()
                        - startTime;

        log.info(
                "Outgoing Response -> Status: {} | Duration: {} ms",
                response.getStatus(),
                duration
        );
    }
}