package com.Point72.LibraryManagement.service.impl;

import com.Point72.LibraryManagement.dto.request.CreateBookRequest;
import com.Point72.LibraryManagement.dto.request.CreateLibrarianRequest;
import com.Point72.LibraryManagement.dto.request.IssueBorrowRequest;
import com.Point72.LibraryManagement.dto.request.ReturnBorrowRequest;
import com.Point72.LibraryManagement.dto.response.BookDTO;
import com.Point72.LibraryManagement.dto.response.LibrarianDTO;
import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.entity.Book;
import com.Point72.LibraryManagement.entity.BookTransaction;
import com.Point72.LibraryManagement.entity.Librarian;
import com.Point72.LibraryManagement.exception.InvalidOperationException;
import com.Point72.LibraryManagement.exception.ResourceNotFoundException;
import com.Point72.LibraryManagement.repository.BookRepository;
import com.Point72.LibraryManagement.repository.LibrarianRepository;
import com.Point72.LibraryManagement.repository.TransactionRepository;
import com.Point72.LibraryManagement.service.IBorrowingService;
import com.Point72.LibraryManagement.service.ILibrarianService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * LibrarianServiceImpl - Service implementation for librarian operations
 */
@Service
@RequiredArgsConstructor
public class LibrarianServiceImpl implements ILibrarianService {

    private final LibrarianRepository librarianRepository;
    private final BookRepository bookRepository;
    private final TransactionRepository transactionRepository;
    private final IBorrowingService borrowingService;

    @Override
    public LibrarianDTO addLibrarian(CreateLibrarianRequest request) {
        // Create new librarian entity
        Librarian librarian = Librarian.builder()
                .name(request.getName())
                .employeeId(request.getEmployeeId())
                .email(request.getEmail())
                .joinedAt(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        // Save librarian
        Librarian savedLibrarian = librarianRepository.save(librarian);

        return LibrarianDTO.fromEntity(savedLibrarian);
    }

    @Override
    public LibrarianDTO getLibrarianByEmployeeId(String employeeId) {
        Librarian librarian = librarianRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Librarian not found with employee ID: " + employeeId));
        return LibrarianDTO.fromEntity(librarian);
    }

    @Override
    public List<LibrarianDTO> getAllLibrarians() {
        return librarianRepository.findAll()
                .stream()
                .map(librarian -> LibrarianDTO.fromEntity(librarian))
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO addBook(CreateBookRequest request, String librarianId) {
        // Verify librarian exists
        Librarian librarian = librarianRepository.findByEmployeeId(librarianId)
                .orElseThrow(() -> new ResourceNotFoundException("Librarian not found with ID: " + librarianId));

        // Create new book entity
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .genre(request.getGenre())
                .publishedYear(request.getPublishedYear())
                .status(Book.BookStatus.AVAILABLE)
                .addedByLibrarianId(librarianId)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Save book
        Book savedBook = bookRepository.save(book);

        // Create transaction record
        BookTransaction transaction = BookTransaction.builder()
                .type(BookTransaction.TransactionType.BOOK_ADDED)
                .bookId(savedBook.getId())
                .librarianId(librarian.getId())
                .description(String.format("Book '%s' by %s added to library", savedBook.getTitle(), savedBook.getAuthor()))
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);

        return BookDTO.fromEntity(savedBook);
    }

    @Override
    public void removeBook(String bookId, String librarianId) {
        // Verify librarian exists
        Librarian librarian = librarianRepository.findByEmployeeId(librarianId)
                .orElseThrow(() -> new ResourceNotFoundException("Librarian not found with ID: " + librarianId));

        // Get book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookId));

        // Verify book is not issued
        if (book.isIssued()) {
            throw new InvalidOperationException("Cannot remove book. Book is currently issued to a client.");
        }

        // Update book status
        book.setStatus(Book.BookStatus.REMOVED);
        book.setUpdatedAt(LocalDateTime.now());
        bookRepository.save(book);

        // Create transaction record
        BookTransaction transaction = BookTransaction.builder()
                .type(BookTransaction.TransactionType.BOOK_REMOVED)
                .bookId(book.getId())
                .librarianId(librarian.getId())
                .description(String.format("Book '%s' removed from library", book.getTitle()))
                .timestamp(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);
    }

    @Override
    public TransactionDTO issueBook(IssueBorrowRequest request, String librarianId) {
        // Verify librarian exists
        librarianRepository.findByEmployeeId(librarianId)
                .orElseThrow(() -> new ResourceNotFoundException("Librarian not found with ID: " + librarianId));

        // Delegate to borrowing service
        return borrowingService.issueBook(request);
    }

    @Override
    public TransactionDTO returnBook(ReturnBorrowRequest request, String librarianId) {
        // Verify librarian exists
        librarianRepository.findByEmployeeId(librarianId)
                .orElseThrow(() -> new ResourceNotFoundException("Librarian not found with ID: " + librarianId));

        // Delegate to borrowing service
        return borrowingService.returnBook(request);
    }
}
