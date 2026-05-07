package com.Point72.LibraryManagement.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Book Entity - Represents a physical book in the library
 * MongoDB Document: books
 */
@Document(collection = "books")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    private String id;

    private String title;
    private String author;

    @Indexed(unique = true)
    private String isbn;

    private String genre;
    private int publishedYear;

    @Builder.Default
    private BookStatus status = BookStatus.AVAILABLE;

    private String issuedTo; // clientId when issued
    private String addedByLibrarianId;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @Builder.Default
    private LocalDateTime updatedAt = LocalDateTime.now();

    /**
     * Book Status Enum
     */
    public enum BookStatus {
        AVAILABLE,
        ISSUED,
        REMOVED
    }

    public boolean isAvailable() {
        return this.status == BookStatus.AVAILABLE;
    }

    public boolean isIssued() {
        return this.status == BookStatus.ISSUED;
    }

    public boolean isRemoved() {
        return this.status == BookStatus.REMOVED;
    }
}