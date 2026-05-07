package com.Point72.LibraryManagement.service.impl;

import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.entity.BookTransaction;
import com.Point72.LibraryManagement.repository.TransactionRepository;
import com.Point72.LibraryManagement.service.ITransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * TransactionServiceImpl - Service implementation for transaction operations
 */
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements ITransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAllByOrderByTimestampDesc()
                .stream()
                .map(transaction -> TransactionDTO.fromEntity(transaction))
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getTransactionsByType(BookTransaction.TransactionType type) {
        return transactionRepository.findByType(type)
                .stream()
                .map(transaction -> TransactionDTO.fromEntity(transaction))
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getTransactionsByClientId(String clientId) {
        return transactionRepository.findByClientId(clientId)
                .stream()
                .map(transaction -> TransactionDTO.fromEntity(transaction))
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionDTO> getTransactionsByBookId(String bookId) {
        return transactionRepository.findByBookId(bookId)
                .stream()
                .map(transaction -> TransactionDTO.fromEntity(transaction))
                .collect(Collectors.toList());
    }
}
