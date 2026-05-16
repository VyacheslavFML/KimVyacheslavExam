package com.example.kimvyacheslavexam.service;

import org.springframework.core.io.Resource;

import org.springframework.web.multipart.MultipartFile;

public interface KimVyacheslavFileService {

    String uploadFile(
            MultipartFile file
    );

    Resource downloadFile(
            String filename
    );
}