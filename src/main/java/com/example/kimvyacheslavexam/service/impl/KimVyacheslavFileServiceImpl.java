package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.exception.KimVyacheslavBadRequestException;
import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.service.KimVyacheslavAsyncService;
import com.example.kimvyacheslavexam.service.KimVyacheslavFileService;

import jakarta.annotation.PostConstruct;

import lombok.RequiredArgsConstructor;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import java.net.MalformedURLException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service

@RequiredArgsConstructor
public class KimVyacheslavFileServiceImpl
        implements KimVyacheslavFileService {

    private final KimVyacheslavAsyncService
            asyncService;

    private final Path uploadPath =
            Paths.get("uploads");



    @PostConstruct
    public void init() {

        try {

            Files.createDirectories(uploadPath);

        } catch (IOException ex) {

            throw new RuntimeException(
                    "Could not create uploads folder"
            );
        }
    }



    @Override
    public String uploadFile(
            MultipartFile file
    ) {

        try {

            if (file.isEmpty()) {

                throw new KimVyacheslavBadRequestException(
                        "File is empty"
                );
            }

            String fileName =
                    file.getOriginalFilename();

            if (
                    fileName == null
                            || fileName.isBlank()
            ) {

                throw new KimVyacheslavBadRequestException(
                        "Invalid file name"
                );
            }

            if (
                    !fileName.endsWith(".png")
                            &&
                            !fileName.endsWith(".jpg")
                            &&
                            !fileName.endsWith(".jpeg")
                            &&
                            !fileName.endsWith(".pdf")
            ) {

                throw new KimVyacheslavBadRequestException(
                        "Only png, jpg, jpeg and pdf files are allowed"
                );
            }

            Path targetLocation =
                    uploadPath.resolve(fileName);

            Files.copy(
                    file.getInputStream(),
                    targetLocation,
                    StandardCopyOption.REPLACE_EXISTING
            );

            asyncService.processUploadedFile(
                    fileName
            );

            return fileName;

        } catch (IOException ex) {

            throw new RuntimeException(
                    "File upload failed"
            );
        }
    }



    @Override
    public Resource downloadFile(
            String fileName
    ) {

        try {

            Path filePath =
                    uploadPath.resolve(fileName);

            Resource resource =
                    new UrlResource(
                            filePath.toUri()
                    );

            if (
                    resource.exists()
                            &&
                            resource.isReadable()
            ) {

                return resource;
            }

            throw new KimVyacheslavResourceNotFoundException(
                    "File not found"
            );

        } catch (MalformedURLException ex) {

            throw new RuntimeException(
                    "File download failed"
            );
        }
    }
}