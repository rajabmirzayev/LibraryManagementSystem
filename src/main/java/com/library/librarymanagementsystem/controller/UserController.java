package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.dto.ApiResponse;
import com.library.librarymanagementsystem.dto.user.*;
import com.library.librarymanagementsystem.service.UserService;
import com.library.librarymanagementsystem.util.enums.Role;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<UpdateUserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest updateUserRequest
    ) {
        var response = userService.updateUser(id, updateUserRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<@NonNull ApiResponse<List<GetUserResponse>>> getAllUsers() {
        var response = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<@NonNull ApiResponse<GetUserResponse>> getUserById(
            @PathVariable Long id
    ) {
        var response = userService.getUserById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("{username}")
    public ResponseEntity<@NonNull ApiResponse<GetUserResponse>> getUserByUsername(
            @PathVariable String username
    ) {
        var response = userService.getUserByUsername(username);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<@NonNull ApiResponse<UpdateUserResponse>> deactivateUser(
            @PathVariable Long id
    ) {
        var response = userService.deactivateUser(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<@NonNull ApiResponse<UpdateUserResponse>> activateUser(
            @PathVariable Long id
    ) {
        var response = userService.activateUser(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<@NonNull ApiResponse<UpdateUserResponse>> updateRole(
            @PathVariable Long id,
            @RequestParam Role role
    ) {
        var response = userService.changeUserRole(id, role);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
