package com.homework.libsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.homework.libsys.model.Borrower;

public interface BorrowerRepository extends JpaRepository<Borrower, Long> {
    
}
