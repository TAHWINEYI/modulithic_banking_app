package com.lisbon.banking_app.DTO;

import com.lisbon.banking_app.Models.ACCOUNT_TYPE;
import com.lisbon.banking_app.Models.Account;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TransactionRequestDTO(

        @NotBlank(message = "Enter transaction amount")
        Double amount,

        LocalDateTime transactionDate,

        @Enumerated(value = EnumType.STRING)
        @NotBlank(message = "select account type from the list below")
        ACCOUNT_TYPE accountType,

        Account account
) {
}
