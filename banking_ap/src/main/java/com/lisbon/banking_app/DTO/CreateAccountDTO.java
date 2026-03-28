package com.lisbon.banking_app.DTO;

import com.lisbon.banking_app.Models.ACCOUNT_TYPE;
import com.lisbon.banking_app.Models.Customer;
import com.lisbon.banking_app.Models.Transactions;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record CreateAccountDTO(
        Long accountId,
        Customer customer,
        Boolean isActive,

        @NotNull
        double balance,

        @Enumerated(EnumType.STRING)
        @NotBlank(message = "choose account type")
        ACCOUNT_TYPE account_type,

        List<Transactions> transactionsList

) {
}
