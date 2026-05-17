package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.dto.user.KimVyacheslavUserResponse;

import com.example.kimvyacheslavexam.service.KimVyacheslavUserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@Tag(
        name = "Users",
        description = "User management APIs"
)

@RequestMapping("/api/users")

@RequiredArgsConstructor
public class KimVyacheslavUserController {

    private final KimVyacheslavUserService
            userService;

    @Operation(
            summary = "Get all users"
    )
    @GetMapping
    public ResponseEntity<
            List<KimVyacheslavUserResponse>
            >
    getAllUsers() {

        return ResponseEntity.ok(

                userService.getAllUsers()
        );
    }

    @Operation(
            summary = "Get user by id"
    )
    @GetMapping("/{id}")
    public ResponseEntity<
            KimVyacheslavUserResponse
            >
    getUserById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(

                userService.getUserById(id)
        );
    }
}