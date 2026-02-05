package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.book.*;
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
                .stock(bookEntity.getStock())
                .pages(bookEntity.getPages())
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
                .stock(createBookRequest.getStock())
                .pages(createBookRequest.getPages())
                .build();
    }

    public BookEntity toBookEntity(UpdateBookRequest updateBookRequest) {
        return BookEntity.builder()
                .title(updateBookRequest.getTitle())
                .author(updateBookRequest.getAuthor())
                .publicationYear(updateBookRequest.getPublicationYear())
                .genre(updateBookRequest.getGenre())
                .available(updateBookRequest.getAvailable())
                .description(updateBookRequest.getDescription())
                .stock(updateBookRequest.getStock())
                .pages(updateBookRequest.getPages())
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
                .stock(bookEntity.getStock())
                .pages(bookEntity.getPages())
                .build();
    }

    public UpdateBookResponse toUpdateBookResponse(BookEntity bookEntity) {
        return UpdateBookResponse.builder()
                .id(bookEntity.getId())
                .title(bookEntity.getTitle())
                .author(bookEntity.getAuthor())
                .publicationYear(bookEntity.getPublicationYear())
                .genre(bookEntity.getGenre())
                .available(bookEntity.isAvailable())
                .description(bookEntity.getDescription())
                .stock(bookEntity.getStock())
                .pages(bookEntity.getPages())
                .build();
    }

    public GetBookResponse toGetBookResponse(BookEntity bookEntity) {
        return GetBookResponse.builder()
                .id(bookEntity.getId())
                .title(bookEntity.getTitle())
                .author(bookEntity.getAuthor())
                .publicationYear(bookEntity.getPublicationYear())
                .genre(bookEntity.getGenre())
                .available(bookEntity.isAvailable())
                .description(bookEntity.getDescription())
                .stock(bookEntity.getStock())
                .pages(bookEntity.getPages())
                .build();
    }
}
