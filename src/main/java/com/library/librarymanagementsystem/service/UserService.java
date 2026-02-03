package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.user.*;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.exception.EmailAlreadyExistException;
import com.library.librarymanagementsystem.exception.PhoneNumberAlreadyExistException;
import com.library.librarymanagementsystem.exception.UserNotFoundException;
import com.library.librarymanagementsystem.mapper.UserMapper;
import com.library.librarymanagementsystem.repository.UserRepository;
import com.library.librarymanagementsystem.util.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public CreateUserResponse createUser(
            CreateUserRequest createUserRequest
    ) {
        checkIfEmailExists(createUserRequest.getEmail());
        checkIfPhoneNumberExists(createUserRequest.getPhoneNumber());

        UserEntity user = userMapper.toUserEntity(createUserRequest);

        userRepository.save(user);

        return userMapper.toCreateUserResponse(user);
    }

    public DeleteUserResponse deleteUser(Long id) {
        UserEntity user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);

        return userMapper.toDeleteUserResponse(user);
    }

    public UpdateUserResponse updateUser(
            Long id,
            UpdateUserRequest updateUserRequest
    ) {
        checkIfEmailExists(updateUserRequest.getEmail());
        checkIfPhoneNumberExists(updateUserRequest.getPhoneNumber());

        UserEntity user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);

        user.setFirstName(updateUserRequest.getFirstName());
        user.setLastName(updateUserRequest.getLastName());
        user.setEmail(updateUserRequest.getEmail());
        user.setPhoneNumber(updateUserRequest.getPhoneNumber());
        user.setPassword(updateUserRequest.getPassword());
        user.setActive(updateUserRequest.getActive());

        userRepository.save(user);

        return userMapper.toUpdateUserResponse(user);
    }

    public List<GetUserResponse> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();

        return users.stream()
                .map(userMapper::toGetUserResponse)
                .toList();
    }

    public GetUserResponse getUserById(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);

        return userMapper.toGetUserResponse(user);
    }

    public UpdateUserResponse deactivateUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);

        user.setActive(false);

        userRepository.save(user);

        return userMapper.toUpdateUserResponse(user);
    }

    public UpdateUserResponse activateUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);

        user.setActive(true);

        userRepository.save(user);

        return userMapper.toUpdateUserResponse(user);
    }

    public UpdateUserResponse changeUserRole(Long id, Role role) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(UserNotFoundException::new);

        user.setRole(role);

        userRepository.save(user);

        return userMapper.toUpdateUserResponse(user);
    }

    public void checkIfEmailExists(String email) {
        userRepository.findByEmail(email)
                .ifPresent(user -> {
                    throw new EmailAlreadyExistException();
                });
    }

    public void checkIfPhoneNumberExists(String phoneNumber) {
        userRepository.findByPhoneNumber(phoneNumber)
                .ifPresent(user -> {
                    throw new PhoneNumberAlreadyExistException();
                });
    }
}
