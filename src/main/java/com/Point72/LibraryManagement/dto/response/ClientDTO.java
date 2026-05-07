package com.Point72.LibraryManagement.dto.response;

import com.Point72.LibraryManagement.entity.Client;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ClientDTO - DTO for client response
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {

    private String id;
    private String name;
    private String email;
    private String phone;
    private int activeBorrows;
    private List<String> borrowedBookIds;
    private LocalDateTime membershipDate;
    private LocalDateTime createdAt;

    public static ClientDTO fromEntity(Client client) {
        return ClientDTO.builder()
                .id(client.getId())
                .name(client.getName())
                .email(client.getEmail())
                .phone(client.getPhone())
                .activeBorrows(client.getActiveBorrows())
                .borrowedBookIds(client.getBorrowedBookIds())
                .membershipDate(client.getMembershipDate())
                .createdAt(client.getCreatedAt())
                .build();
    }
}

