package com.training.bookStore.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookRequest {

    @NotBlank(message = "Title is required")
    private String isbn;
    private String title;
    private Long authorId;

    @Min(value = 1000, message = "Year must be valid")
    private int yearPublished;
}
