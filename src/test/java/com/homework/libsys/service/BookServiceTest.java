package com.homework.libsys.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.homework.libsys.dto.BookRequestDto;
import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.exception.ResourceNotFoundException;
import com.homework.libsys.model.Book;
import com.homework.libsys.model.Borrower;
import com.homework.libsys.repository.BookRepository;
import com.homework.libsys.repository.BorrowerRepository;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BorrowerRepository borrowerRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void addBook_ShouldSaveAndReturnBook() {
        // Given
        BookRequestDto request = new BookRequestDto("Clean Code", "Robert C. Martin");
        Book savedBook = new Book(1L, "Clean Code", "Robert C. Martin", null);
        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        // When
        BookResponseDto response = bookService.addBook(request);

        // Then
        assertNotNull(response);
        assertEquals("Clean Code", response.getTitle());
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void borrowBook_ShouldLinkBorrowerToBook() {
        // Given
        Long bookId = 1L;
        Long borrowerId = 2L;
        Book book = new Book(bookId, "Clean Code", "Robert C. Martin", null);
        Borrower borrower = new Borrower(borrowerId, "John Doe", "john@example.com", new ArrayList<>());
        
        when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));
        when(borrowerRepository.findById(borrowerId)).thenReturn(Optional.of(borrower));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        // When
        BookResponseDto response = bookService.borrowBook(bookId, borrowerId);

        // Then
        assertNotNull(response);
        assertEquals(borrowerId, response.getBorrowerId());
        verify(bookRepository).save(book);
    }

    @Test
    void borrowBook_ShouldThrowException_WhenBookAlreadyBorrowed() {
        // Given
        Long bookId = 1L;
        Long borrowerId = 2L;
        Borrower existingBorrower = new Borrower(3L, "Jane Doe", "jane@example.com", new ArrayList<>());
        Book book = new Book(bookId, "Clean Code", "Robert C. Martin", existingBorrower);
        
        when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));
        when(borrowerRepository.findById(borrowerId)).thenReturn(Optional.of(new Borrower(borrowerId, "John Doe", "john@example.com", new ArrayList<>())));

        // When & Then
        assertThrows(IllegalStateException.class, () -> bookService.borrowBook(bookId, borrowerId));
    }

    @Test
    void borrowBook_ShouldThrowException_WhenBookNotFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> bookService.borrowBook(1L, 1L));
    }
}
