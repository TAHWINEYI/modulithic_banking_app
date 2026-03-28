package com.lisbon.banking_app.DTO;

import com.lisbon.banking_app.Models.Account;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record CustomerRequestDTO(
        @NotBlank(message = "FirstName should not be blank")
        String FirstName,

        @NotBlank(message = "LastName should not be blank")
        String LastName,

        @Email(message = "invalid email please try again")
        @NotBlank(message = "email address is required")
        String Email,

        @NotBlank(message = "password is required")
        @Size(min = 8, max = 20,message = "password length should between 8 and 20 characters long")
        String Password,

        LocalDateTime CreatedDate,
        LocalDateTime UpdatedDate,
        String UpdatedBy,
        List<Account> accountList
) {
}
