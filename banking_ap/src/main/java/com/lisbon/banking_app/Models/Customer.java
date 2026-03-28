package com.lisbon.banking_app.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "customer_id")
    private Long id;

    @Column(name = "first_name")
    private String FirstName;
    @Column(name = "last_name")
    private String LastName;
    @Email
    private String Email;

    @Column(name = "password")
    private String Password;

    @Column(name = "created_date")
    private LocalDateTime CreatedDate;

    @Column(name = "updated_date")
    private LocalDateTime UpdatedDate;

    @Column(name = "created_by")
    private String UpdatedBy;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "customer")
    @JsonIgnore
    private List<Account> accountList = new ArrayList<>();

    public void addAccount(Account account) {
        accountList.add(account);
        account.setCustomer(this);
    }

    public void removeAccount(Account account) {
        accountList.remove(account);
        account.setCustomer(null);
    }
}