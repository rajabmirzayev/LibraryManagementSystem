package com.library.librarymanagementsystem.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateUserRequest {
    @NotBlank(message = "First Name must not be blank")
    @Size(min = 3, max = 30, message = "First Name must be between 3 and 30 characters")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "You can only enter uppercase and lowercase letters for First Name")
    String firstName;

    @Size(min = 3, max = 30, message = "Last Name must be between 3 and 30 characters")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "You can only enter uppercase and lowercase letters for Last Name")
    String lastName;

    @NotBlank(message = "Username must not be blank")
    @Size(min = 3, max = 30, message = "Username must be between 3 and 30 characters")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Username can only contain letters and numbers")
    String username;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Please enter a valid email")
    @Size(min = 5, max = 254, message = "Email must be between 5 and 254 characters")
    String email;

    @NotBlank(message = "Password must not be blank")
    @Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,16}$", message = "Password must be between 8 and 16 characters, containing at least one letter and one number")
    String password;

    @NotBlank(message = "Phone Number must not be blank")
    @Size(min = 9, max = 17, message = "Phone Number must be between 9 and 17 characters")
    @Pattern(regexp = "^\\+994(50|51|77|99|10|12|55|70)\\d{7}$", message = "Please enter valid Phone Number") // The phone number must be submitted from the front end in the following format: +994123456789
    String phoneNumber;
}
