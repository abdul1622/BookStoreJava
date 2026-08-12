package com.training.bookStore.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {
    private String isbn;
    private String title;
    private Long authorId;
    private String authorName;
    private int yearPublished;
}
