package com.Point72.LibraryManagement.dto.response;

import com.Point72.LibraryManagement.entity.Librarian;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * LibrarianDTO - DTO for librarian response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LibrarianDTO {

    private String id;
    private String name;
    private String employeeId;
    private String email;
    private LocalDateTime joinedAt;
    private LocalDateTime createdAt;

    public static LibrarianDTO fromEntity(Librarian librarian) {
        return LibrarianDTO.builder()
                .id(librarian.getId())
                .name(librarian.getName())
                .employeeId(librarian.getEmployeeId())
                .email(librarian.getEmail())
                .joinedAt(librarian.getJoinedAt())
                .createdAt(librarian.getCreatedAt())
                .build();
    }
}
