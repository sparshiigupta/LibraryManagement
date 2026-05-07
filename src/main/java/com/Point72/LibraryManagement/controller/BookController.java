package com.Point72.LibraryManagement.controller;

import com.Point72.LibraryManagement.dto.response.BookDTO;
import com.Point72.LibraryManagement.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * BookController - REST API endpoints for book operations
 * Read-only operations for clients to browse books
 */
@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final IBookService bookService;

    /**
     * Get all books
     * GET /api/books
     */
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookDTO> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    /**
     * Get book by ID
     * GET /api/books/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable String id) {
        BookDTO book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    /**
     * Search books by title
     * GET /api/books/search?title=clean
     */
    @GetMapping("/search")
    public ResponseEntity<List<BookDTO>> searchByTitle(@RequestParam String title) {
        List<BookDTO> books = bookService.searchByTitle(title);
        return ResponseEntity.ok(books);
    }

    /**
     * Search books by author
     * GET /api/books/author?author=martin
     */
    @GetMapping("/author")
    public ResponseEntity<List<BookDTO>> searchByAuthor(@RequestParam String author) {
        List<BookDTO> books = bookService.searchByAuthor(author);
        return ResponseEntity.ok(books);
    }

    /**
     * Get available books
     * GET /api/books/available
     */
    @GetMapping("/available")
    public ResponseEntity<List<BookDTO>> getAvailableBooks() {
        List<BookDTO> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
}
