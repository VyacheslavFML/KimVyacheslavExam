package com.example.kimvyacheslavexam.controller;

import com.example.kimvyacheslavexam.service.KimVyacheslavFileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

import org.springframework.core.io.Resource;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

@RestController

@Tag(
        name = "Files",
        description = "File upload and download APIs"
)

@RequestMapping("/api/files")

@RequiredArgsConstructor
public class KimVyacheslavFileController {

    private final KimVyacheslavFileService
            fileService;

    @Operation(
            summary = "Upload file"
    )
    @PostMapping(
            value = "/upload",
            consumes =
                    MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String>
    uploadFile(
            @RequestParam("file")
            MultipartFile file
    ) {

        if (file.isEmpty()) {

            return ResponseEntity.badRequest()
                    .body("File is empty");
        }

        return ResponseEntity.ok(
                fileService.uploadFile(file)
        );
    }

    @Operation(
            summary = "Download file"
    )
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource>
    downloadFile(
            @PathVariable String filename
    ) {

        Resource file =
                fileService.downloadFile(
                        filename
                );

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,

                        "attachment; filename=\""
                                + file.getFilename()
                                + "\""
                )

                .body(file);
    }
}