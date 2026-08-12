package com.training.bookStore.services;

import com.training.bookStore.dtos.APIResponse;
import com.training.bookStore.dtos.AuthorResponse;
import com.training.bookStore.dtos.BookRequest;
import com.training.bookStore.dtos.BookResponse;
import com.training.bookStore.models.Author;
import com.training.bookStore.models.Book;
import com.training.bookStore.repos.AuthorRepo;
import com.training.bookStore.repos.BookRepo;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {
    final BookRepo bookRepo;
    final AuthorRepo authorRepo;

    public BookService(BookRepo bookRepo, AuthorRepo authorRepo) {
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
    }

    public APIResponse<?> createBook(BookRequest bookRequest) {
        if(bookRepo.existsByIsbn(bookRequest.getIsbn())) {
            return new APIResponse<>(false, "Book already exists");
        }
        Author author = authorRepo.findById(bookRequest.getAuthorId()).orElseThrow(()-> new RuntimeException("Author Not Found"));
        Book book = Book.builder()
                .isbn(bookRequest.getIsbn())
                .title(bookRequest.getTitle())
                .yearPublished(bookRequest.getYearPublished())
                .author(author)
                .build();
        Book savedBook = bookRepo.save(book);
        assert author != null;
        BookResponse bookResponse =  mapToBookResponse(savedBook);
        return new APIResponse<>(bookResponse,"Book created successfully");
    }

    @Transactional(readOnly = true)
    public APIResponse<Page<BookResponse>> getBooks(Pageable pageable) {
        Page<BookResponse> books = bookRepo.findAll(pageable)
                .map(this::mapToBookResponse);

        return new APIResponse<>(books, "Books retrieved successfully");
    }


    private BookResponse mapToBookResponse(Book book) {
        return BookResponse.builder()
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .authorId(book.getAuthor().getId())
                .authorName(book.getAuthor().getName())
                .yearPublished(book.getYearPublished())
                .build();
    }

    @Transactional
    public APIResponse<BookResponse> updateBook(String isbn, @Valid BookRequest bookRequest) {
        Book book = bookRepo.findByIsbn(isbn).orElseThrow(()->new RuntimeException("Book not Found"));
        book.setTitle(bookRequest.getTitle());
        book.setYearPublished(bookRequest.getYearPublished());
        BookResponse bookResponse = mapToBookResponse(book);
        return new APIResponse<>(bookResponse, "Book updated successfully");
    }

    @Transactional
    public APIResponse<Void> deleteBook(String isbn) {
        int rowsAffected = bookRepo.deleteByIsbn(isbn);

        if (rowsAffected == 0) {
            throw new RuntimeException("Book not found with ISBN: " + isbn);
        }
        return new APIResponse<>(null, "Book deleted successfully");
    }

    @Transactional(readOnly = true)
    public APIResponse<BookResponse> getBookByIsbn(String isbn) {
        Book book =  bookRepo.findByIsbn(isbn).orElseThrow(()->new RuntimeException("Book not found with ISBN: " + isbn));
        BookResponse bookResponse = mapToBookResponse(book);
        return new APIResponse<>(bookResponse, "Book retrieved successfully");
    }
}
