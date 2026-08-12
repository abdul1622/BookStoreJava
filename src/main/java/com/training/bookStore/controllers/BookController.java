package com.training.bookStore.controllers;

import com.training.bookStore.dtos.*;
import com.training.bookStore.models.Book;
import com.training.bookStore.services.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<APIResponse<?>> createBook(@RequestBody BookRequest bookRequest) {
        APIResponse<?> response = bookService.createBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<BookResponse>> getBooks(
            @PageableDefault(page = 0, size = 20, sort = "isbn") Pageable pageable) {

        Page<BookResponse> books = bookService.getBooks(pageable).getData();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<BookResponse> getBook(@PathVariable String isbn) {
        APIResponse<BookResponse> response = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(response.getData());
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<APIResponse<BookResponse>> updateBook(
            @PathVariable String isbn,
            @Valid @RequestBody BookRequest bookRequest) {

        APIResponse<BookResponse> response = bookService.updateBook(isbn, bookRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{isbn}")
    public ResponseEntity<APIResponse<Void>> deleteBook(
            @PathVariable String isbn
    ){
        APIResponse<Void> response = bookService.deleteBook(isbn);
        return ResponseEntity.ok(response);
    }

}
