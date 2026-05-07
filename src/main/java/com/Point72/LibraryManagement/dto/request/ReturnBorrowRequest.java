package com.Point72.LibraryManagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ReturnBorrowRequest - DTO for returning a book
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnBorrowRequest {

    @NotBlank(message = "Client ID is required")
    private String clientId;

    @NotBlank(message = "Book ID is required")
    private String bookId;
}
