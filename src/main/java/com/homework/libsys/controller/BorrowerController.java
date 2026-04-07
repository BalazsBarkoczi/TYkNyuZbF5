package com.homework.libsys.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.dto.BorrowerRequestDto;
import com.homework.libsys.dto.BorrowerResponseDto;
import com.homework.libsys.service.BorrowerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/borrowers")
@RequiredArgsConstructor
public class BorrowerController {

    private final BorrowerService borrowerService;

    @PostMapping
    public ResponseEntity<BorrowerResponseDto> createBorrower(@Valid @RequestBody BorrowerRequestDto request) {
        return new ResponseEntity<>(borrowerService.createBorrower(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowerResponseDto> getBorrower(@PathVariable Long id) {
        return ResponseEntity.ok(borrowerService.getBorrower(id));
    }

    @GetMapping("/{id}/books")
    public List<BookResponseDto> getBorrowedBooks(@PathVariable Long id) {
        return borrowerService.getBorrowedBooks(id);
    }
}
