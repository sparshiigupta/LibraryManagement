package com.Point72.LibraryManagement.service.impl;

import com.Point72.LibraryManagement.dto.response.BookDTO;
import com.Point72.LibraryManagement.entity.Book;
import com.Point72.LibraryManagement.exception.ResourceNotFoundException;
import com.Point72.LibraryManagement.repository.BookRepository;
import com.Point72.LibraryManagement.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * BookServiceImpl - Service implementation for book operations
 * Read-only operations for clients to browse books
 */
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {

    private final BookRepository bookRepository;

    @Override
    public BookDTO getBookById(String bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookId));
        return BookDTO.fromEntity(book);
    }

    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(book -> BookDTO.fromEntity(book))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchByTitle(String title) {
        return bookRepository.findByTitle(title)
                .stream()
                .map(book -> BookDTO.fromEntity(book))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> searchByAuthor(String author) {
        return bookRepository.findByAuthor(author)
                .stream()
                .map(book -> BookDTO.fromEntity(book))
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> getAvailableBooks() {
        return bookRepository.findByStatus(Book.BookStatus.AVAILABLE)
                .stream()
                .map(book -> BookDTO.fromEntity(book))
                .collect(Collectors.toList());
    }
}
