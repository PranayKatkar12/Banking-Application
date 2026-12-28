package com.bank.transaction.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status = TransactionStatus.PENDING;

    private String fromAccount;
    private String toAccount;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    private String failureReason;
    private Instant createdAt = Instant.now();

    public Transaction(TransactionType type, String from, String to, BigDecimal amount) {
        this.type = type;
        this.fromAccount = from;
        this.toAccount = to;
        this.amount = amount;
    }

    public void succeed() {
        status = TransactionStatus.SUCCESS;
    }

    public void fail(String reason){
        status = TransactionStatus.FAILED;
        failureReason = reason;
    }
}
