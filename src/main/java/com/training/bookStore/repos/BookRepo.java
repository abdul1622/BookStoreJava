package com.training.bookStore.repos;

import com.training.bookStore.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BookRepo extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
    Boolean existsByIsbn(String isbn);

    @Modifying
    @Query("DELETE FROM Book b WHERE b.isbn = :isbn")
    int deleteByIsbn(String isbn);
}
