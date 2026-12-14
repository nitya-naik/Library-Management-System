package com.nitya.LibraryBackend.mapper;

import com.nitya.LibraryBackend.dto.BookDto;
import com.nitya.LibraryBackend.entity.Book;

public class BookMapper {
    public static BookDto mapToBookDto(Book book){
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPrice(),
                book.getPublishedDate(),
                book.getAvailableCopies()
        );
    }

    public static Book mapToBook(BookDto bookDto){
        return new Book(
            bookDto.getId(),
            bookDto.getTitle(),
            bookDto.getAuthor(),
            bookDto.getIsbn(),
            bookDto.getPrice(),
            bookDto.getPublishedDate(),
            bookDto.getAvailableCopies()
        );
    }
}
