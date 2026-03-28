package com.lisbon.banking_app.DTOMappers;

import com.lisbon.banking_app.DTO.AccountResponseDTO;
import com.lisbon.banking_app.DTO.CreateAccountDTO;
import com.lisbon.banking_app.Models.Account;
import com.lisbon.banking_app.Models.Customer;
import jakarta.transaction.Transactional;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@Builder
@Transactional
public class AccountMapper {

    public Account toAccountEntity(CreateAccountDTO request) {
        return Account.builder()
                .ACC_TYPE(request.account_type())
                .balance(request.balance())
                .customer(
                        request.customer() != null
                                ? Customer.builder()
                                .id(request.accountId())
                                .build() : null
                )
                .isActive(request.isActive())
                .transactions(request.transactionsList())
                .build();
    }

    @Transactional
    public Account updateAccount(Account existingAccount, CreateAccountDTO request) {
        Consumer<Account> update = account -> {
            if(existingAccount.getBalance() != null) {
                double newBalance;
                newBalance = existingAccount.getBalance() + request.balance();
                existingAccount.setBalance(newBalance);
            }
            else
                existingAccount.setBalance(request.balance());

            if(account.getIsActive() != null && account.getIsActive())
                existingAccount.setIsActive(true);
            existingAccount.setIsActive(false);

            if(existingAccount.getCustomer() != null)
                existingAccount.setCustomer(request.customer());
            existingAccount.setCustomer(existingAccount.getCustomer());

            if(existingAccount.getACC_TYPE() != null)
                existingAccount.setACC_TYPE(request.account_type());
            existingAccount.setACC_TYPE(existingAccount.getACC_TYPE());

            if(account.getTransactions() != null) {
                existingAccount.setTransactions(request.transactionsList());
            }
            existingAccount.setTransactions(existingAccount.getTransactions());
        };
        update.accept(existingAccount);
        return existingAccount;
    }

    public AccountResponseDTO getAccountResponseDTO(Account account) {
        return AccountResponseDTO.builder()
                .account_type(account.getACC_TYPE())
                .balance(account.getBalance())
                .isActive(account.getIsActive())
                .customerId(account.getCustomer().getId())
                .build();
    }
}
