package com.Point72.LibraryManagement.service.impl;

import com.Point72.LibraryManagement.dto.request.IssueBorrowRequest;
import com.Point72.LibraryManagement.dto.request.ReturnBorrowRequest;
import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.entity.Book;
import com.Point72.LibraryManagement.entity.BookTransaction;
import com.Point72.LibraryManagement.entity.Client;
import com.Point72.LibraryManagement.exception.InvalidOperationException;
import com.Point72.LibraryManagement.exception.ResourceNotFoundException;
import com.Point72.LibraryManagement.repository.BookRepository;
import com.Point72.LibraryManagement.repository.ClientRepository;
import com.Point72.LibraryManagement.repository.TransactionRepository;
import com.Point72.LibraryManagement.service.IBorrowingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * BorrowingServiceImpl - Service implementation for borrowing operations
 */
@Service
@RequiredArgsConstructor
public class BorrowingServiceImpl implements IBorrowingService {

    private final BookRepository bookRepository;
    private final ClientRepository clientRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public TransactionDTO issueBook(IssueBorrowRequest request) {
        // Fetch client and book
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + request.getClientId()));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + request.getBookId()));

        // Validate client can borrow more books
        if (!client.canBorrowMore()) {
            throw new InvalidOperationException(
                String.format("Client has reached maximum borrowing limit of 5 books. Current borrows: %d",
                    client.getActiveBorrows())
            );
        }

        // Validate book is available
        if (!book.isAvailable()) {
            throw new InvalidOperationException(
                String.format("Book '%s' is not available. Current status: %s",
                    book.getTitle(), book.getStatus())
            );
        }

        // Validate book has not been removed
        if (book.isRemoved()) {
            throw new InvalidOperationException(
                String.format("Book '%s' has been removed from the library and cannot be borrowed",
                    book.getTitle())
            );
        }

        // Update book status
        book.setStatus(Book.BookStatus.ISSUED);
        book.setIssuedTo(client.getId());
        book.setUpdatedAt(LocalDateTime.now());
        bookRepository.save(book);

        // Update client's active borrows
        client.incrementActiveBorrows();
        client.getBorrowedBookIds().add(book.getId());
        clientRepository.save(client);

        // Create transaction record
        BookTransaction transaction = BookTransaction.builder()
                .type(BookTransaction.TransactionType.BOOK_ISSUED)
                .bookId(book.getId())
                .clientId(client.getId())
                .description(String.format("Book '%s' issued to %s", book.getTitle(), client.getName()))
                .timestamp(LocalDateTime.now())
                .build();
        BookTransaction savedTransaction = transactionRepository.save(transaction);

        return TransactionDTO.fromEntity(savedTransaction);
    }

    @Override
    public TransactionDTO returnBook(ReturnBorrowRequest request) {
        // Fetch client and book
        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + request.getClientId()));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + request.getBookId()));

        // Verify book is issued to this client
        if (!book.isIssued() || !book.getIssuedTo().equals(client.getId())) {
            throw new ResourceNotFoundException("Book is not issued to this client or doesn't exist");
        }

        // Update book status
        book.setStatus(Book.BookStatus.AVAILABLE);
        book.setIssuedTo(null);
        book.setUpdatedAt(LocalDateTime.now());
        bookRepository.save(book);

        // Update client's active borrows
        client.decrementActiveBorrows();
        client.getBorrowedBookIds().remove(book.getId());
        clientRepository.save(client);

        // Create transaction record
        BookTransaction transaction = BookTransaction.builder()
                .type(BookTransaction.TransactionType.BOOK_RETURNED)
                .bookId(book.getId())
                .clientId(client.getId())
                .description(String.format("Book '%s' returned by %s", book.getTitle(), client.getName()))
                .timestamp(LocalDateTime.now())
                .build();
        BookTransaction savedTransaction = transactionRepository.save(transaction);

        return TransactionDTO.fromEntity(savedTransaction);
    }
}
