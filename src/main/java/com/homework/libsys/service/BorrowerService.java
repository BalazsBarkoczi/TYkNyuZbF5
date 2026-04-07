package com.homework.libsys.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.dto.BorrowerRequestDto;
import com.homework.libsys.dto.BorrowerResponseDto;
import com.homework.libsys.exception.ResourceNotFoundException;
import com.homework.libsys.model.Book;
import com.homework.libsys.model.Borrower;
import com.homework.libsys.repository.BorrowerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BorrowerService {

    private final BorrowerRepository borrowerRepository;

    @Transactional
    public BorrowerResponseDto createBorrower(BorrowerRequestDto request) {
        Borrower borrower = new Borrower();
        borrower.setName(request.getName());
        borrower.setEmail(request.getEmail());
        return toDto(borrowerRepository.save(borrower));
    }

    public BorrowerResponseDto getBorrower(Long id) {
        Borrower borrower = borrowerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
        return toDto(borrower);
    }

    public List<BookResponseDto> getBorrowedBooks(Long id) {
        Borrower borrower = borrowerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + id));
        
        return borrower.getBorrowedBooks().stream()
                .map(book -> BookResponseDto.builder()
                        .id(book.getId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .borrowerId(borrower.getId())
                        .build())
                .collect(Collectors.toList());
    }

    private BorrowerResponseDto toDto(Borrower borrower) {
        return BorrowerResponseDto.builder()
                .id(borrower.getId())
                .name(borrower.getName())
                .email(borrower.getEmail())
                .borrowedBookIds(borrower.getBorrowedBooks().stream()
                        .map(Book::getId)
                        .collect(Collectors.toList()))
                .build();
    }
}
