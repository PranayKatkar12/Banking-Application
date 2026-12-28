package com.bank.transaction.service;

import com.bank.transaction.dto.MoneyRequest;
import com.bank.transaction.dto.TransferRequest;
import com.bank.transaction.entity.Transaction;

import java.util.List;

public interface TransactionService {
    Transaction deposit(MoneyRequest request);
    Transaction withdraw(MoneyRequest request);
    Transaction transfer(TransferRequest request);
    List<Transaction> history(String number);
}
