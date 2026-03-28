package com.lisbon.banking_app.Services;

import com.lisbon.banking_app.DTO.AccountResponseDTO;
import com.lisbon.banking_app.DTO.CreateAccountDTO;
import com.lisbon.banking_app.DTOMappers.AccountMapper;
import com.lisbon.banking_app.Models.Account;
import com.lisbon.banking_app.Repositories.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }


    public AccountResponseDTO getAccountById(Long accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found with id: " + accountId
                        )
                );
        return accountMapper.getAccountResponseDTO(account);
    }

    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(accountMapper::getAccountResponseDTO)
                .toList();
    }

    public AccountResponseDTO createAccount(CreateAccountDTO createAccountDTO) {
        if(accountRepository.existsAccountNumber(String.valueOf(createAccountDTO.accountId())))
            throw new RuntimeException("Account number already exists");
        Account entity = new Account();
        Account saved = accountRepository.save(entity);
        return accountMapper.getAccountResponseDTO(saved);

    }

    public AccountResponseDTO updateAccount(CreateAccountDTO accountDTO, Long accountId) {
        Account existingAccount = accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new RuntimeException("Account not found with id: " + accountId)
                );

        // check duplicate account number only if changed
        if (!existingAccount.getAccount_id().equals(accountDTO.accountId())
                && accountRepository.existsAccountNumber(String.valueOf(accountDTO.accountId())))
        {
            throw new RuntimeException(
                    "Account number already exists: " + accountDTO.accountId()
            );
        }
        Account updatedEntity = accountMapper.updateAccount(existingAccount, accountDTO);
        Account saved = accountRepository.save(updatedEntity);
        return accountMapper.getAccountResponseDTO(saved);
    }

    public void deleteAccount(Long accountId) {
        if(accountRepository.existsAccountNumber(String.valueOf(accountId)))
            accountRepository.deleteById(accountId);
        throw new RuntimeException("Account not found with id: " + accountId);
    }
}
