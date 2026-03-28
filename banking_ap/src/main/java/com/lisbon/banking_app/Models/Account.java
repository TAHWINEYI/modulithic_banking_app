package com.lisbon.banking_app.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "account")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "account_id", nullable = false)
    private Long account_id;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL,optional = false)
    @JoinColumn(name = "customer_id", unique = true, nullable = false)
    @JsonBackReference
    private Customer customer;

    @Column(name = "isActive")
    private Boolean isActive;

    @Column(name = "balance")
    private Double balance;

    @Column(name = "account_type")
    private ACCOUNT_TYPE ACC_TYPE;

    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY, mappedBy = "account")
    @JsonIgnore
    private List<Transactions> transactions = new ArrayList<>();

    public void addTransaction(Transactions transaction) {
        transactions.add(transaction);
        transaction.setAccount(this);
    }

    public void removeTransaction(Transactions transaction) {
        transactions.remove(transaction);
        transaction.setAccount(null);
    }

}