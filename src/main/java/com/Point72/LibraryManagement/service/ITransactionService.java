package com.Point72.LibraryManagement.service;

import com.Point72.LibraryManagement.dto.response.TransactionDTO;
import com.Point72.LibraryManagement.entity.BookTransaction;

import java.util.List;

public interface ITransactionService {
    List<TransactionDTO> getAllTransactions();
    List<TransactionDTO> getTransactionsByType(BookTransaction.TransactionType type);
    List<TransactionDTO> getTransactionsByClientId(String clientId);
    List<TransactionDTO> getTransactionsByBookId(String bookId);
}

