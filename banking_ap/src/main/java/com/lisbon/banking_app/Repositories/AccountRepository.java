package com.lisbon.banking_app.Repositories;

import com.lisbon.banking_app.Models.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    @Query(value = """
        SELECT EXISTS (
            SELECT 1
            FROM account
            WHERE account_number = :accountNumber
        )""", nativeQuery = true
    )
    Boolean existsAccountNumber(@Param("accountNumber") String accountNumber);
}
