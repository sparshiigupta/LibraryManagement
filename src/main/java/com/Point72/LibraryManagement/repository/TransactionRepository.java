package com.Point72.LibraryManagement.repository;

import com.Point72.LibraryManagement.entity.BookTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends MongoRepository<BookTransaction, String> {
    List<BookTransaction> findByType(BookTransaction.TransactionType type);
    List<BookTransaction> findByBookId(String bookId);
    List<BookTransaction> findByClientId(String clientId);
    List<BookTransaction> findAllByOrderByTimestampDesc();
}
