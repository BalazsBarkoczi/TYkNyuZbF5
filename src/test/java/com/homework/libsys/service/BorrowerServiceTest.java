package com.homework.libsys.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.homework.libsys.dto.BookResponseDto;
import com.homework.libsys.dto.BorrowerRequestDto;
import com.homework.libsys.dto.BorrowerResponseDto;
import com.homework.libsys.exception.ResourceNotFoundException;
import com.homework.libsys.model.Book;
import com.homework.libsys.model.Borrower;
import com.homework.libsys.repository.BorrowerRepository;

@ExtendWith(MockitoExtension.class)
public class BorrowerServiceTest {

    @Mock
    private BorrowerRepository borrowerRepository;

    @InjectMocks
    private BorrowerService borrowerService;

    @Test
    void createBorrower_ShouldSaveAndReturnBorrower() {
        // Given
        BorrowerRequestDto request = new BorrowerRequestDto("John Doe", "john@example.com");
        Borrower savedBorrower = new Borrower(1L, "John Doe", "john@example.com", new ArrayList<>());
        when(borrowerRepository.save(any(Borrower.class))).thenReturn(savedBorrower);

        // When
        BorrowerResponseDto response = borrowerService.createBorrower(request);

        // Then
        assertNotNull(response);
        assertEquals("John Doe", response.getName());
        assertEquals("john@example.com", response.getEmail());
        verify(borrowerRepository).save(any(Borrower.class));
    }

    @Test
    void getBorrower_ShouldReturnBorrower_WhenExists() {
        // Given
        Long id = 1L;
        Borrower borrower = new Borrower(id, "John Doe", "john@example.com", new ArrayList<>());
        when(borrowerRepository.findById(id)).thenReturn(Optional.of(borrower));

        // When
        BorrowerResponseDto response = borrowerService.getBorrower(id);

        // Then
        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals("John Doe", response.getName());
    }

    @Test
    void getBorrower_ShouldThrowException_WhenNotFound() {
        // Given
        when(borrowerRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> borrowerService.getBorrower(1L));
    }

    @Test
    void getBorrowedBooks_ShouldReturnList() {
        // Given
        Long id = 1L;
        Borrower borrower = new Borrower(id, "John Doe", "john@example.com", new ArrayList<>());
        Book book = new Book(10L, "Java 21 Guide", "Expert", borrower);
        borrower.getBorrowedBooks().add(book);

        when(borrowerRepository.findById(id)).thenReturn(Optional.of(borrower));

        // When
        List<BookResponseDto> books = borrowerService.getBorrowedBooks(id);

        // Then
        assertNotNull(books);
        assertEquals(1, books.size());
        assertEquals("Java 21 Guide", books.get(0).getTitle());
    }
}
