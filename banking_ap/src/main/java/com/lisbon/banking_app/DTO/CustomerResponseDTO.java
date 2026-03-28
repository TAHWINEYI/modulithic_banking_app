package com.lisbon.banking_app.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CustomerResponseDTO(
        String firstName,
        String lastName,
        String email,
        String password,
        @JsonFormat(pattern = "YYYY-MM-DD")
        LocalDateTime createdDate,
        @JsonFormat(pattern = "YYYY-MM-DD")
        LocalDateTime updateDate,
        String updateBy

) {
}
