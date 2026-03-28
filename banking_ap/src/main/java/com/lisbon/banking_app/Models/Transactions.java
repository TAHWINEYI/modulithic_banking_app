package com.lisbon.banking_app.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "transaction_id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "amount")
    private Double amount;

    @CreatedDate
    @Column(name="transaction_time")
    private LocalDateTime transactionDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type")
    private ACCOUNT_TYPE accountType;

    @ManyToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id", unique = true, nullable = false)
    @JsonBackReference
    private Account account;

}