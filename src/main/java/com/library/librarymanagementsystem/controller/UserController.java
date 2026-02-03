package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.user.CreateUserRequest;
import com.library.librarymanagementsystem.dto.user.CreateUserResponse;
import com.library.librarymanagementsystem.dto.user.DeleteUserResponse;
import com.library.librarymanagementsystem.service.UserService;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<@NonNull ApiResponse<CreateUserResponse>> createUser(
            @Valid @RequestBody CreateUserRequest createUserRequest
    ) {
        var response = userService.createUser(createUserRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<DeleteUserResponse>> deleteUser(
            @PathVariable Long id
    ) {
        var response = userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
