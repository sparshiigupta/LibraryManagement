package com.Point72.LibraryManagement.service;

import com.Point72.LibraryManagement.dto.request.IssueBorrowRequest;
import com.Point72.LibraryManagement.dto.request.ReturnBorrowRequest;
import com.Point72.LibraryManagement.dto.response.TransactionDTO;

public interface IBorrowingService {
    TransactionDTO issueBook(IssueBorrowRequest request);
    TransactionDTO returnBook(ReturnBorrowRequest request);
}

