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

import com.homework.libsys.dto.BookRequestDto;
import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public List<BookResponseDto> listBooks() {
        return bookService.listAllBooks();
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> addBook(@Valid @RequestBody BookRequestDto request) {
        return new ResponseEntity<>(bookService.addBook(request), HttpStatus.CREATED);
    }

    @PostMapping("/{bookId}/borrow/{borrowerId}")
    public ResponseEntity<BookResponseDto> borrowBook(
            @PathVariable Long bookId, 
            @PathVariable Long borrowerId) {
        return ResponseEntity.ok(bookService.borrowBook(bookId, borrowerId));
    }
}
