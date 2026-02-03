package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.book.*;
import com.library.librarymanagementsystem.entity.BookEntity;
import com.library.librarymanagementsystem.service.BookService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<@NonNull ApiResponse<CreateBookResponse>> createBook(
            @Valid @RequestBody CreateBookRequest request
    ) {
        var response = bookService.createBook(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<DeleteBookResponse>> deleteBook(
            @PathVariable Long id
    ) {
        var response = bookService.deleteBook(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<UpdateBookResponse>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookRequest request
    ) {
        var response = bookService.updateBook(id, request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<@NonNull ApiResponse<List<GetBookResponse>>> getAllBooks() {
        var response = bookService.getAllBooks();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<GetBookResponse>> getBookById(
            @PathVariable Long id
    ) {
        var response = bookService.getBookById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<@NonNull ApiResponse<UpdateBookResponse>> deactivateBookById(
            @PathVariable Long id
    ) {
        var response = bookService.deactivateBookWithId(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<@NonNull ApiResponse<UpdateBookResponse>> activateBookById(
            @PathVariable Long id
    ) {
        var response = bookService.activateBookWithId(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
