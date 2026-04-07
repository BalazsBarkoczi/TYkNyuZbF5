package com.homework.libsys.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.homework.libsys.dto.BookRequestDto;
import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.exception.ResourceNotFoundException;
import com.homework.libsys.model.Book;
import com.homework.libsys.model.Borrower;
import com.homework.libsys.repository.BookRepository;
import com.homework.libsys.repository.BorrowerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    public List<BookResponseDto> listAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public BookResponseDto addBook(BookRequestDto request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        return toDto(bookRepository.save(book));
    }

    @Transactional
    public BookResponseDto borrowBook(Long bookId, Long borrowerId) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));

        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrower not found with id: " + borrowerId));

        if (book.getBorrower() != null) {
            throw new IllegalStateException("Book is already borrowed by someone else");
        }

        book.setBorrower(borrower);
        borrower.getBorrowedBooks().add(book);

        Book savedBook = bookRepository.save(book);

        return toDto(savedBook);

    }

    private BookResponseDto toDto(Book book) {
        return BookResponseDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .borrowerId(book.getBorrower() != null ? book.getBorrower().getId() : null)
                .build();
    }
}
