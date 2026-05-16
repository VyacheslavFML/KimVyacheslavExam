package com.example.kimvyacheslavexam.mapper;

import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavBorrowRecord;

import org.springframework.stereotype.Component;

@Component
public class KimVyacheslavBorrowRecordMapper {

    public KimVyacheslavBorrowRecordResponse toResponse(
            KimVyacheslavBorrowRecord record
    ) {

        KimVyacheslavBorrowRecordResponse response =
                new KimVyacheslavBorrowRecordResponse();

        response.setId(record.getId());

        response.setUserName(
                record.getUser().getFullName()
        );

        response.setBookTitle(
                record.getBook().getTitle()
        );

        response.setBorrowDate(
                record.getBorrowDate()
        );

        response.setReturnDate(
                record.getReturnDate()
        );

        response.setReturned(
                record.getReturned()
        );

        return response;
    }
}