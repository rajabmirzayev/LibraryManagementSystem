package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.book.CreateBookRequest;
import com.library.librarymanagementsystem.dto.book.CreateBookResponse;
import com.library.librarymanagementsystem.dto.book.DeleteBookResponse;
import com.library.librarymanagementsystem.entity.BookEntity;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public CreateBookResponse toCreateUserResponse(
            BookEntity bookEntity
    ) {
        return CreateBookResponse.builder()
                .id(bookEntity.getId())
                .title(bookEntity.getTitle())
                .author(bookEntity.getAuthor())
                .publicationYear(bookEntity.getPublicationYear())
                .genre(bookEntity.getGenre())
                .available(bookEntity.isAvailable())
                .description(bookEntity.getDescription())
                .build();
    }

    public BookEntity toBookEntity(CreateBookRequest createBookRequest) {
        return BookEntity.builder()
                .title(createBookRequest.getTitle())
                .author(createBookRequest.getAuthor())
                .publicationYear(createBookRequest.getPublicationYear())
                .genre(createBookRequest.getGenre())
                .available(true)
                .description(createBookRequest.getDescription())
                .build();
    }

    public DeleteBookResponse toDeleteBookResponse(BookEntity bookEntity) {
        return DeleteBookResponse.builder()
                .id(bookEntity.getId())
                .title(bookEntity.getTitle())
                .author(bookEntity.getAuthor())
                .publicationYear(bookEntity.getPublicationYear())
                .genre(bookEntity.getGenre())
                .description(bookEntity.getDescription())
                .build();
    }
}
