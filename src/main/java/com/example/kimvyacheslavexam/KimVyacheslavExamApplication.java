package com.example.kimvyacheslavexam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class KimVyacheslavExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(KimVyacheslavExamApplication.class, args);
    }

}
