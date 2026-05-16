package com.example.kimvyacheslavexam.service;

import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordRequest;
import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordResponse;

import java.util.List;

public interface KimVyacheslavBorrowRecordService {

    KimVyacheslavBorrowRecordResponse borrowBook(
            KimVyacheslavBorrowRecordRequest request
    );

    KimVyacheslavBorrowRecordResponse returnBook(
            Long id
    );

    List<KimVyacheslavBorrowRecordResponse>
    getAllBorrowRecords();
}