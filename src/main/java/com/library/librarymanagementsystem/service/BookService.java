package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.book.*;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.exception.BookNotFoundException;
import com.library.librarymanagementsystem.mapper.BookMapper;
import com.library.librarymanagementsystem.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;
    private final BookRepository bookRepository;

    public CreateBookResponse createBook(
            CreateBookRequest createBookRequest
    ) {
        BookEntity book = bookMapper.toBookEntity(createBookRequest);

        bookRepository.save(book);

        return bookMapper.toCreateUserResponse(book);
    }

    public DeleteBookResponse deleteBook(Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(BookNotFoundException::new);

        bookRepository.delete(book);

        return bookMapper.toDeleteBookResponse(book);
    }

    public UpdateBookResponse updateBook(Long id, UpdateBookRequest updateBookRequest) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(BookNotFoundException::new);

        BookEntity updatedBook = bookMapper.toBookEntity(updateBookRequest);
        updatedBook.setId(book.getId());

        bookRepository.save(updatedBook);

        return bookMapper.toUpdateBookResponse(updatedBook);
    }

    public List<GetBookResponse> getAllBooks() {
        List<BookEntity> books = bookRepository.findAll();

        return books.stream()
                .map(bookMapper::toGetBookResponse)
                .toList();
    }

    public GetBookResponse getBookById(Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(BookNotFoundException::new);

        return bookMapper.toGetBookResponse(book);
    }

    public UpdateBookResponse deactivateBookWithId(Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(BookNotFoundException::new);

        book.setAvailable(false);
        bookRepository.save(book);

        return bookMapper.toUpdateBookResponse(book);
    }

    public UpdateBookResponse activateBookWithId(Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(BookNotFoundException::new);

        book.setAvailable(true);
        bookRepository.save(book);

        return bookMapper.toUpdateBookResponse(book);
    }

    public BookEntity reserveBook(BookEntity bookEntity) {
        bookEntity.setStock(bookEntity.getStock() - 1);

        if (bookEntity.getStock() == 0) {
            bookEntity.setAvailable(false);
        }
        bookRepository.save(bookEntity);

        return bookEntity;
    }
}
