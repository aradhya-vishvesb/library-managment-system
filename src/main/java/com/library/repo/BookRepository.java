package com.library.repo;

import com.library.model.Book;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(String t, String a, String i);
    List<Book> findByAvailableCopiesGreaterThan(int n);
}
