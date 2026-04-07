package com.homework.libsys.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.homework.libsys.model.Book;
import com.homework.libsys.model.Borrower;
import com.homework.libsys.repository.BookRepository;
import com.homework.libsys.repository.BorrowerRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;

    @Override
    public void run(String... args) throws Exception {
        if (borrowerRepository.count() > 0 || bookRepository.count() > 0) {
            return;
        }

        // 1. Create Borrowers
        Borrower alice = new Borrower();
        alice.setName("Alice Smith");
        alice.setEmail("alice@example.com");

        Borrower bob = new Borrower();
        bob.setName("Bob Jones");
        bob.setEmail("bob@example.com");

        borrowerRepository.saveAll(List.of(alice, bob));

        // 2. Create Books
        Book book1 = new Book();
        book1.setTitle("Clean Code");
        book1.setAuthor("Robert C. Martin");

        Book book2 = new Book();
        book2.setTitle("The Pragmatic Programmer");
        book2.setAuthor("Andrew Hunt");

        Book book3 = new Book();
        book3.setTitle("Spring in Action");
        book3.setAuthor("Craig Walls");

        Book book4 = new Book();
        book4.setTitle("Effective Java");
        book4.setAuthor("Joshua Bloch");

        Book book5 = new Book();
        book5.setTitle("Design Patterns");
        book5.setAuthor("Erich Gamma");

        // 3. Borrow some books
        book1.setBorrower(alice);
        book2.setBorrower(alice);
        book3.setBorrower(bob);

        bookRepository.saveAll(List.of(book1, book2, book3, book4, book5));

        System.out.println("Data Seeding completed successfully!");
    }
}
