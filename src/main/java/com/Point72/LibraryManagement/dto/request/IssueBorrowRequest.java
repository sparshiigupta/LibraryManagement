package com.Point72.LibraryManagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * IssueBorrowRequest - DTO for borrowing a book
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IssueBorrowRequest {

    @NotBlank(message = "Client ID is required")
    private String clientId;

    @NotBlank(message = "Book ID is required")
    private String bookId;
}
