package com.example.kimvyacheslavexam.service.impl;

import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordRequest;
import com.example.kimvyacheslavexam.dto.borrow.KimVyacheslavBorrowRecordResponse;

import com.example.kimvyacheslavexam.entity.KimVyacheslavBook;
import com.example.kimvyacheslavexam.entity.KimVyacheslavBorrowRecord;
import com.example.kimvyacheslavexam.entity.KimVyacheslavUser;

import com.example.kimvyacheslavexam.exception.KimVyacheslavBadRequestException;
import com.example.kimvyacheslavexam.exception.KimVyacheslavResourceNotFoundException;

import com.example.kimvyacheslavexam.mapper.KimVyacheslavBorrowRecordMapper;

import com.example.kimvyacheslavexam.repository.KimVyacheslavBookRepository;
import com.example.kimvyacheslavexam.repository.KimVyacheslavBorrowRecordRepository;
import com.example.kimvyacheslavexam.repository.KimVyacheslavUserRepository;

import com.example.kimvyacheslavexam.service.KimVyacheslavAsyncService;
import com.example.kimvyacheslavexam.service.KimVyacheslavBorrowRecordService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KimVyacheslavBorrowRecordServiceImpl
        implements KimVyacheslavBorrowRecordService {

    private final KimVyacheslavBorrowRecordRepository
            borrowRecordRepository;

    private final KimVyacheslavUserRepository
            userRepository;

    private final KimVyacheslavBookRepository
            bookRepository;

    private final KimVyacheslavBorrowRecordMapper
            borrowRecordMapper;

    private final KimVyacheslavAsyncService
            asyncService;

    @Override
    public KimVyacheslavBorrowRecordResponse
    borrowBook(
            KimVyacheslavBorrowRecordRequest request
    ) {

        KimVyacheslavUser user =
                userRepository.findById(
                        request.getUserId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "User not found"
                        )
                );

        KimVyacheslavBook book =
                bookRepository.findById(
                        request.getBookId()
                ).orElseThrow(() ->
                        new KimVyacheslavResourceNotFoundException(
                                "Book not found"
                        )
                );

        if (book.getQuantity() <= 0) {

            throw new KimVyacheslavBadRequestException(
                    "Book is not available"
            );
        }

        book.setQuantity(
                book.getQuantity() - 1
        );

        bookRepository.save(book);

        KimVyacheslavBorrowRecord record =
                new KimVyacheslavBorrowRecord();

        record.setUser(user);
        record.setBook(book);

        record.setBorrowDate(
                LocalDate.now()
        );

        record.setReturned(false);

        borrowRecordRepository.save(record);

        asyncService.processBorrowNotification(
                user.getFullName(),
                book.getTitle()
        );

        return borrowRecordMapper.toResponse(record);
    }

    @Override
    public KimVyacheslavBorrowRecordResponse
    returnBook(
            Long id
    ) {

        KimVyacheslavBorrowRecord record =
                borrowRecordRepository.findById(id)
                        .orElseThrow(() ->
                                new KimVyacheslavResourceNotFoundException(
                                        "Borrow record not found"
                                )
                        );

        if (record.getReturned()) {

            throw new KimVyacheslavBadRequestException(
                    "Book already returned"
            );
        }

        record.setReturned(true);

        record.setReturnDate(
                LocalDate.now()
        );

        KimVyacheslavBook book =
                record.getBook();

        book.setQuantity(
                book.getQuantity() + 1
        );

        bookRepository.save(book);

        borrowRecordRepository.save(record);

        return borrowRecordMapper.toResponse(record);
    }

    @Override
    public List<KimVyacheslavBorrowRecordResponse>
    getAllBorrowRecords() {

        return borrowRecordRepository.findAll()
                .stream()
                .map(
                        borrowRecordMapper::toResponse
                )
                .toList();
    }
}