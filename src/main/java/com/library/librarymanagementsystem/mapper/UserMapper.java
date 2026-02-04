package com.library.librarymanagementsystem.mapper;

import com.library.librarymanagementsystem.dto.user.*;
import com.library.librarymanagementsystem.entity.UserEntity;
import com.library.librarymanagementsystem.util.enums.Role;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class UserMapper {
    public UserEntity toUserEntity(CreateUserRequest createUserRequest) {
        return UserEntity.builder()
                .firstName(createUserRequest.getFirstName())
                .lastName(createUserRequest.getLastName())
                .username(createUserRequest.getUsername())
                .email(createUserRequest.getEmail())
                .password(createUserRequest.getPassword())
                .phoneNumber(createUserRequest.getPhoneNumber())
                .role(Role.GUEST)
                .reservationCount(0)
                .registrationDate(LocalDate.now())
                .active(true)
                .build();
    }

    public CreateUserResponse toCreateUserResponse(UserEntity userEntity) {
        return CreateUserResponse.builder()
                .id(userEntity.getId())
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .phoneNumber(userEntity.getPhoneNumber())
                .role(userEntity.getRole())
                .reservationCount(userEntity.getReservationCount())
                .registrationDate(LocalDate.now())
                .active(userEntity.isActive())
                .build();
    }

    public DeleteUserResponse toDeleteUserResponse(UserEntity userEntity) {
        return DeleteUserResponse.builder()
                .id(userEntity.getId())
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .phoneNumber(userEntity.getPhoneNumber())
                .role(userEntity.getRole())
                .reservationCount(userEntity.getReservationCount())
                .registrationDate(LocalDate.now())
                .build();
    }

    public UpdateUserResponse toUpdateUserResponse(UserEntity userEntity) {
        return UpdateUserResponse.builder()
                .id(userEntity.getId())
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .phoneNumber(userEntity.getPhoneNumber())
                .role(userEntity.getRole())
                .reservationCount(userEntity.getReservationCount())
                .registrationDate(LocalDate.now())
                .active(userEntity.isActive())
                .build();
    }

    public GetUserResponse toGetUserResponse(UserEntity userEntity) {
        return GetUserResponse.builder()
                .id(userEntity.getId())
                .firstName(userEntity.getFirstName())
                .lastName(userEntity.getLastName())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .phoneNumber(userEntity.getPhoneNumber())
                .role(userEntity.getRole())
                .reservationCount(userEntity.getReservationCount())
                .registrationDate(LocalDate.now())
                .active(userEntity.isActive())
                .build();
    }
}
