package com.training.bookStore.controllers;

import com.training.bookStore.dtos.APIResponse;
import com.training.bookStore.dtos.AuthorRequest;
import com.training.bookStore.dtos.AuthorResponse;
import com.training.bookStore.dtos.BookResponse;
import com.training.bookStore.services.AuthorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/author")
public class AuthorController {

    final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<APIResponse<?>> createAuthor(@Valid @RequestBody AuthorRequest authorRequest) {
        APIResponse<AuthorResponse> response = authorService.createAuthor(authorRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<AuthorResponse>> getAuthors(
            @PageableDefault(page = 0, size = 20, sort = "id") Pageable pageable) {

        Page<AuthorResponse> authors = authorService.getAuthors(pageable);
        return ResponseEntity.ok(authors);
    }
    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthor(@PathVariable Long id) {
        APIResponse<AuthorResponse> response = authorService.getAuthorById(id);
        return ResponseEntity.ok(response.getData());
    }


    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<AuthorResponse>> updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody AuthorRequest authorRequest) {

        APIResponse<AuthorResponse> response = authorService.updateAuthor(id, authorRequest);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<Void>> deleteAuthor(
            @PathVariable Long id
    ){
        APIResponse<Void> response = authorService.deleteAuthor(id);
        return ResponseEntity.ok(response);
    }
}
