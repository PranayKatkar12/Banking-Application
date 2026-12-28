package com.bank.account.entity;

import com.bank.account.exception.BusinessException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "ACCOUNTS")
@Getter
@NoArgsConstructor
@Setter
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private String holderName;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    public Account(String accountNumber, String holderName, BigDecimal balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void credit(BigDecimal amount){
        balance = balance.add(amount);
    }

    public void debit(BigDecimal amount){
        if(balance.compareTo(amount) < 0) {
            throw new BusinessException("Insufficient Balance");
        }

        balance = balance.subtract(amount);
    }

}
