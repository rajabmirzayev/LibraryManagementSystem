package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.book.CreateBookRequest;
import com.library.librarymanagementsystem.dto.book.CreateBookResponse;
import com.library.librarymanagementsystem.dto.book.DeleteBookResponse;
import com.library.librarymanagementsystem.service.BookService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @DeleteMapping("{id}")
    public ResponseEntity<@NonNull ApiResponse<DeleteBookResponse>> deleteBook(
            @PathVariable Long id
    ) {
        var response = bookService.deleteBook(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
