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
 * Librarian Entity - Represents a librarian managing books
 * MongoDB Document: librarians
 */
@Document(collection = "librarians")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Librarian {

    @Id
    private String id;

    private String name;

    private String employeeId;

    @Indexed(unique = true)
    private String email;

    @Builder.Default
    private LocalDateTime joinedAt = LocalDateTime.now();

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
