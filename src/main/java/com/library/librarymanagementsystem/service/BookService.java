package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.book.CreateBookRequest;
import com.library.librarymanagementsystem.dto.book.CreateBookResponse;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.mapper.BookMapper;
import com.library.librarymanagementsystem.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;
    private final BookRepository bookRepository;

    public CreateBookResponse createBook(
            CreateBookRequest createBookRequest
    ) {
        BookEntity book = bookMapper.toBookEntity(createBookRequest);

        System.out.println(book);

        bookRepository.save(book);

        return bookMapper.toCreateUserResponse(book);
    }
}
