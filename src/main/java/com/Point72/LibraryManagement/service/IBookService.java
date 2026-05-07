package com.Point72.LibraryManagement.service;

import com.Point72.LibraryManagement.dto.response.BookDTO;

import java.util.List;

public interface IBookService {
    BookDTO getBookById(String bookId);
    List<BookDTO> getAllBooks();
    List<BookDTO> searchByTitle(String title);
    List<BookDTO> searchByAuthor(String author);
    List<BookDTO> getAvailableBooks();
}
