package com.Point72.LibraryManagement.dto.response;

import com.Point72.LibraryManagement.entity.Book;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * BookDTO - DTO for book response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {

    private String id;
    private String title;
    private String author;
    private String isbn;
    private String genre;
    private int publishedYear;
    private String status;
    private String issuedTo;
    private String addedByLibrarianId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static BookDTO fromEntity(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .genre(book.getGenre())
                .publishedYear(book.getPublishedYear())
                .status(book.getStatus().toString())
                .issuedTo(book.getIssuedTo())
                .addedByLibrarianId(book.getAddedByLibrarianId())
                .createdAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .build();
    }
}

