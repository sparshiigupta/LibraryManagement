package com.Point72.LibraryManagement.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

/**
 * BookTransaction Entity - Audit trail for all operations
 * MongoDB Document: book_transactions
 */
@Document(collection = "book_transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookTransaction {

    @Id
    private String id;

    @Indexed
    @Field("type")
    private TransactionType type;

    @Field("book_id")
    @Indexed
    private String bookId;

    @Field("client_id")
    @Indexed
    private String clientId;

    @Field("librarian_id")
    private String librarianId;

    @Field("description")
    private String description;

    @Indexed(direction = org.springframework.data.mongodb.core.index.IndexDirection.DESCENDING)
    @Field("timestamp")
    private LocalDateTime timestamp;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum TransactionType {
        BOOK_ADDED,
        BOOK_REMOVED,
        CLIENT_REGISTERED,
        BOOK_ISSUED,
        BOOK_RETURNED
    }
}

