package com.Point72.LibraryManagement.controller;

import com.Point72.LibraryManagement.dto.request.CreateBookRequest;
import com.Point72.LibraryManagement.dto.request.CreateLibrarianRequest;
import com.Point72.LibraryManagement.dto.request.IssueBorrowRequest;
import com.Point72.LibraryManagement.dto.request.ReturnBorrowRequest;
import com.Point72.LibraryManagement.dto.response.BookDTO;
import com.Point72.LibraryManagement.dto.response.LibrarianDTO;
import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.service.ILibrarianService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * LibrarianController - REST API endpoints for librarian operations
 * Librarians can manage books (add/remove/issue/return) and manage their own data
 */
@RestController
@RequestMapping("/api/librarians")
@RequiredArgsConstructor
public class LibrarianController {

    private final ILibrarianService librarianService;

    /**
     * Add a new librarian
     * POST /api/librarians
     */
    @PostMapping
    public ResponseEntity<LibrarianDTO> addLibrarian(
            @Valid @RequestBody CreateLibrarianRequest request) {

        LibrarianDTO librarian = librarianService.addLibrarian(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(librarian);
    }

    /**
     * Add a new book (Librarian only)
     * POST /api/librarians/{librarianId}/books
     */
    @PostMapping("/{librarianId}/books")
    public ResponseEntity<BookDTO> addBook(
            @PathVariable String librarianId,
            @Valid @RequestBody CreateBookRequest request) {

        BookDTO book = librarianService.addBook(request, librarianId);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    /**
     * Remove a book (Librarian only)
     * DELETE /api/librarians/{librarianId}/books/{bookId}
     */
    @DeleteMapping("/{librarianId}/books/{bookId}")
    public ResponseEntity<Void> removeBook(
            @PathVariable String librarianId,
            @PathVariable String bookId) {

        librarianService.removeBook(bookId, librarianId);
        return ResponseEntity.ok().build();
    }

    /**
     * Get all librarians
     * GET /api/librarians
     */
    @GetMapping
    public ResponseEntity<List<LibrarianDTO>> getAllLibrarians() {
        List<LibrarianDTO> librarians = librarianService.getAllLibrarians();
        return ResponseEntity.ok(librarians);
    }

    /**
     * Get librarian by Employee ID
     * GET /api/librarians/employee/{employeeId}
     */
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<LibrarianDTO> getLibrarianByEmployeeId(@PathVariable String employeeId) {
        LibrarianDTO librarian = librarianService.getLibrarianByEmployeeId(employeeId);
        return ResponseEntity.ok(librarian);
    }

    /**
     * Issue (borrow) a book (Librarian only)
     * POST /api/librarians/{librarianId}/books/issue
     */
    @PostMapping("/{librarianId}/books/issue")
    public ResponseEntity<TransactionDTO> issueBook(
            @PathVariable String librarianId,
            @Valid @RequestBody IssueBorrowRequest request) {

        TransactionDTO transaction = librarianService.issueBook(request, librarianId);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    /**
     * Return a borrowed book (Librarian only)
     * POST /api/librarians/{librarianId}/books/return
     */
    @PostMapping("/{librarianId}/books/return")
    public ResponseEntity<TransactionDTO> returnBook(
            @PathVariable String librarianId,
            @Valid @RequestBody ReturnBorrowRequest request) {

        TransactionDTO transaction = librarianService.returnBook(request, librarianId);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }
}
