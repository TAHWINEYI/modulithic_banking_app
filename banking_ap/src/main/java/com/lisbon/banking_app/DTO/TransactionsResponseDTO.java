package com.lisbon.banking_app.DTO;

import com.lisbon.banking_app.Models.ACCOUNT_TYPE;
import com.lisbon.banking_app.Models.Account;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TransactionsResponseDTO(
        Double amount,
        LocalDateTime transactionDate,
        ACCOUNT_TYPE accountType,
        Account account
) {
}
