package com.Point72.LibraryManagement.service;

import com.Point72.LibraryManagement.dto.request.CreateBookRequest;
import com.Point72.LibraryManagement.dto.request.CreateLibrarianRequest;
import com.Point72.LibraryManagement.dto.request.IssueBorrowRequest;
import com.Point72.LibraryManagement.dto.request.ReturnBorrowRequest;
import com.Point72.LibraryManagement.dto.response.BookDTO;
import com.Point72.LibraryManagement.dto.response.LibrarianDTO;
import com.Point72.LibraryManagement.dto.response.TransactionDTO;

import java.util.List;

public interface ILibrarianService {
    LibrarianDTO addLibrarian(CreateLibrarianRequest request);
    LibrarianDTO getLibrarianByEmployeeId(String employeeId);
    List<LibrarianDTO> getAllLibrarians();
    BookDTO addBook(CreateBookRequest request, String librarianId);
    void removeBook(String bookId, String librarianId);
    TransactionDTO issueBook(IssueBorrowRequest request, String librarianId);
    TransactionDTO returnBook(ReturnBorrowRequest request, String librarianId);
}
