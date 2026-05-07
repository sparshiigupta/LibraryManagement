package com.Point72.LibraryManagement.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CreateLibrarianRequest - DTO for adding a new librarian
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateLibrarianRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Employee ID is required")
    private String employeeId;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
}
