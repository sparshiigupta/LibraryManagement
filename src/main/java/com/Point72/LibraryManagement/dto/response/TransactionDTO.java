package com.Point72.LibraryManagement.dto.response;

import com.Point72.LibraryManagement.entity.BookTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * TransactionDTO - DTO for transaction response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {

    private String id;
    private String type;
    private String bookId;
    private String clientId;
    private String librarianId;
    private String description;
    private LocalDateTime timestamp;
    private LocalDateTime createdAt;

    public static TransactionDTO fromEntity(BookTransaction transaction) {
        return TransactionDTO.builder()
                .id(transaction.getId())
                .type(transaction.getType().toString())
                .bookId(transaction.getBookId())
                .clientId(transaction.getClientId())
                .librarianId(transaction.getLibrarianId())
                .description(transaction.getDescription())
                .timestamp(transaction.getTimestamp())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}

