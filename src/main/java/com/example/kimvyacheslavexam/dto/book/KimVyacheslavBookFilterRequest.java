package com.example.kimvyacheslavexam.dto.book;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class KimVyacheslavBookFilterRequest {

    private String keyword;

    private Long categoryId;

    private Integer page = 0;

    private Integer size = 10;

    private String sortBy = "title";

    private String direction = "asc";
}