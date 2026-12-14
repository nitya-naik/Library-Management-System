package com.nitya.LibraryBackend.service.impl;

import com.nitya.LibraryBackend.dto.BookDto;
import com.nitya.LibraryBackend.entity.Book;
import com.nitya.LibraryBackend.exception.DuplicateResourceException;
import com.nitya.LibraryBackend.exception.ResourceNotFoundException;
import com.nitya.LibraryBackend.mapper.BookMapper;
import com.nitya.LibraryBackend.repository.BookRepository;
import com.nitya.LibraryBackend.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    @Override
    public BookDto createBook(BookDto bookDto) {
        if (bookRepository.existsByIsbn(bookDto.getIsbn())) {
            throw new DuplicateResourceException("Book already exists with ISBN: " + bookDto.getIsbn()); //
        }
        Book book = BookMapper.mapToBook(bookDto);
        book.setId(null);
        Book savedBook = bookRepository.save(book);
        return BookMapper.mapToBookDto(savedBook);
    }

    @Override
    public BookDto getBookById(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()-> new ResourceNotFoundException("Book with this id not found: " + bookId));
        return BookMapper.mapToBookDto(book) ;
    }

    @Override
    public List<BookDto> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(book -> BookMapper.mapToBookDto(book))       //BookMapper::mapToBookDto
                .toList();
    }

    @Override
    public BookDto updateBook(Long bookId, BookDto bookDto) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(()-> new ResourceNotFoundException("Not found with this id:" + bookId));

        if (bookRepository.existsByIsbnAndIdNot(bookDto.getIsbn(), bookId)) {
            throw new DuplicateResourceException("Another book already exists with ISBN: " + bookDto.getIsbn());
        }

        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setIsbn(bookDto.getIsbn());
        book.setPrice(bookDto.getPrice());
        book.setPublishedDate(bookDto.getPublishedDate());
        book.setAvailableCopies(bookDto.getAvailableCopies());

        Book updatedBook = bookRepository.save(book);
        return BookMapper.mapToBookDto(updatedBook);
    }

    @Override
    public void deleteBook(Long bookId) {
        bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book does not exist with id: " + bookId));
        bookRepository.deleteById(bookId);
    }
}
