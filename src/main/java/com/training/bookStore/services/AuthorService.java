package com.training.bookStore.services;

import com.training.bookStore.dtos.APIResponse;
import com.training.bookStore.dtos.AuthorRequest;
import com.training.bookStore.dtos.AuthorResponse;
import com.training.bookStore.dtos.BookResponse;
import com.training.bookStore.models.Author;
import com.training.bookStore.models.Book;
import com.training.bookStore.repos.AuthorRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {
    final AuthorRepo authorRepo;

    public AuthorService(AuthorRepo authorRepo) {
        this.authorRepo = authorRepo;
    }

    @Transactional
    public APIResponse<AuthorResponse> createAuthor(AuthorRequest authorRequest) {
        Author author = Author.builder()
                .name(authorRequest.getName())
                .age(authorRequest.getAge())
                .build();

        Author savedAuthor = authorRepo.save(author);

        AuthorResponse authorResponse = AuthorResponse.builder()
                .id(savedAuthor.getId())
                .name(savedAuthor.getName())
                .age(savedAuthor.getAge())
                .build();

        return new APIResponse<>(authorResponse, "Author created successfully");
    }

    public Page<AuthorResponse> getAuthors(Pageable pageable) {
        return authorRepo.findAll(pageable).map((Author author)-> new AuthorResponse(author.getId(),author.getName(),author.getAge()));
    }

    @Transactional
    public APIResponse<AuthorResponse> updateAuthor(Long id, AuthorRequest authorRequest) {
        Author author = authorRepo.findById(id).orElseThrow(()-> new RuntimeException("Author not found"));
        author.setName(authorRequest.getName());
        author.setAge(authorRequest.getAge());

        AuthorResponse authorResponse = AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .age(author.getAge())
                .build();
        return new APIResponse<>(authorResponse,"Author updated successfully");
    }

    @Transactional
    public APIResponse<Void> deleteAuthor(Long id) {
        if(!authorRepo.existsById(id)) {
            throw new RuntimeException("Author not found");
        }
        authorRepo.deleteById(id);
        return new APIResponse<>(null,"Author deleted successfully");
    }

    @Transactional(readOnly = true)
    public APIResponse<AuthorResponse> getAuthorById(Long id) {
        Author author = authorRepo.findById(id).orElseThrow(()->new RuntimeException("Author not found with ID: " + id));
        AuthorResponse authorResponse = AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .age(author.getAge())
                .build();;
        return new APIResponse<>(authorResponse, "Author retrieved successfully");
    }
}
