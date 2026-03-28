package com.lisbon.banking_app.DTOMappers;

import com.lisbon.banking_app.DTO.TransactionRequestDTO;
import com.lisbon.banking_app.DTO.TransactionsResponseDTO;
import com.lisbon.banking_app.Models.Transactions;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Builder
public class TransactionMapper {

    public Transactions entityToTransaction(TransactionRequestDTO account) {
      return Transactions.builder()
              .transactionDate(account.transactionDate())
              .accountType(account.accountType())
              .amount(account.amount())
              .account(account.account())
              .build();
    }

    public Transactions updateTransaction(TransactionRequestDTO account, Transactions transaction) {
        Consumer<Transactions> update = transactions -> {
            transactions.setTransactionDate(account.transactionDate());
            transactions.setAccountType(account.accountType());
            transactions.setAmount(account.amount());
            transactions.setAccount(account.account());

        };
        update.accept(transaction);
        return transaction;
    }

    public TransactionsResponseDTO getTransactionRespond(Transactions transactions)
    {
        return TransactionsResponseDTO.builder()
                .transactionDate(transactions.getTransactionDate())
                .accountType(transactions.getAccountType())
                .amount(transactions.getAmount())
                .account(transactions.getAccount())
                .build();
    }

}
