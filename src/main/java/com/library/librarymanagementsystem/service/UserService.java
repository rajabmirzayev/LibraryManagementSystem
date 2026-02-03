package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.dto.user.CreateUserRequest;
import com.library.librarymanagementsystem.dto.user.CreateUserResponse;
import com.library.librarymanagementsystem.dto.user.DeleteUserResponse;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.exception.EmailAlreadyExistException;
import com.library.librarymanagementsystem.exception.PhoneNumberAlreadyExistException;
import com.library.librarymanagementsystem.exception.UserNotFoundException;
import com.library.librarymanagementsystem.mapper.UserMapper;
import com.library.librarymanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
