package com.Point72.LibraryManagement.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Client Entity - Represents a registered library member
 * MongoDB Document: clients
 */
@Document(collection = "clients")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    private String id;

    private String name;

    @Indexed(unique = true)
    private String email;

    private String phone;

    @Builder.Default
    private int activeBorrows = 0;

    @Builder.Default
    private List<String> borrowedBookIds = new ArrayList<>();

    @Builder.Default
    private LocalDateTime membershipDate = LocalDateTime.now();

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public boolean canBorrowMore() {
        return this.activeBorrows < 5;
    }

    public int getRemainingBorrowCapacity() {
        return 5 - this.activeBorrows;
    }

    public void incrementActiveBorrows() {
        if (this.activeBorrows < 5) {
            this.activeBorrows++;
        }
    }

    public void decrementActiveBorrows() {
        if (this.activeBorrows > 0) {
            this.activeBorrows--;
        }
    }
}

