package com.nitya.LibraryBackend.service;

import com.nitya.LibraryBackend.dto.BookDto;

import java.util.List;

public interface BookService {
    BookDto createBook(BookDto bookDto);

    BookDto getBookById(Long bookId);

    List<BookDto> getAllBooks();

    BookDto updateBook(Long bookId, BookDto bookDto);

    void deleteBook(Long bookId);
}
