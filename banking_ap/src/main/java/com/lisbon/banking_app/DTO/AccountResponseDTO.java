package com.lisbon.banking_app.DTO;

import com.lisbon.banking_app.Models.ACCOUNT_TYPE;
import lombok.Builder;

@Builder
public record AccountResponseDTO(
        Long accountId,
        Long customerId,
        Boolean isActive,
        double balance,
        ACCOUNT_TYPE account_type
) {

}
