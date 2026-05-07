package com.Point72.LibraryManagement.controller;

import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.entity.BookTransaction;
import com.Point72.LibraryManagement.service.ITransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TransactionController - REST API endpoints for transaction operations
 * Read-only operations for viewing transaction history
 */
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final ITransactionService transactionService;

    /**
     * Get all transactions
     * GET /api/transactions
     */
    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    /**
     * Get transactions by type
     * GET /api/transactions/type?type=BOOK_ISSUED
     */
    @GetMapping("/type")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByType(
            @RequestParam BookTransaction.TransactionType type) {

        List<TransactionDTO> transactions = transactionService.getTransactionsByType(type);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Get transactions by client ID
     * GET /api/transactions/client/{clientId}
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByClientId(
            @PathVariable String clientId) {

        List<TransactionDTO> transactions = transactionService.getTransactionsByClientId(clientId);
        return ResponseEntity.ok(transactions);
    }

    /**
     * Get transactions by book ID
     * GET /api/transactions/book/{bookId}
     */
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByBookId(
            @PathVariable String bookId) {

        List<TransactionDTO> transactions = transactionService.getTransactionsByBookId(bookId);
        return ResponseEntity.ok(transactions);
    }
}
