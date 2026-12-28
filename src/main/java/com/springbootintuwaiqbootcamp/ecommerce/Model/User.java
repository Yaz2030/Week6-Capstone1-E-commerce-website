package com.springbootintuwaiqbootcamp.ecommerce.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty(message = "User ID must not be empty")
    private String id;

    @NotEmpty(message = "Username cannot be empty")
    @Size(min = 6, message = "username have to be more than 5 length long")
    private String username;

    @NotEmpty(message = "password cannot be empty")
    @Size(min = 7, message = "password have to be more than 6 length long")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#&()–\\[{}\\]:;',?/*~$^+=<>]).+$",
            message = "Password must contain at least one letter, digit, symbol of !@#&()–[{}]:;',?/*~$^+=<>")// check it please
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email
    private String email;

    @NotEmpty(message = "role cannot be empty")
    @Pattern(regexp = "(Admin|Customer)", message = "Role have to be either ( Admin / Customer )")
    private String role;

    @NotNull(message = "Balance cannot be null")
    @Positive(message = "Balance must be positive")
    private Double balance;


    //extra
    @NotNull(message = "The registered date cannot be null")
    @PastOrPresent(message = "The registered date must be in present or past only")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registeredAt;

    @NotNull(message = "Loyalty point cannot be null")
    @PositiveOrZero(message = "Loyalty point must be zero or above")
    private Integer loyaltyPoints;

    private boolean frozen = false;


}
