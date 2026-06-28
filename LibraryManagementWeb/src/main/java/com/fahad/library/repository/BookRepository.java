package com.fahad.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fahad.library.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByTitleContainingIgnoreCase(String keyword);

}