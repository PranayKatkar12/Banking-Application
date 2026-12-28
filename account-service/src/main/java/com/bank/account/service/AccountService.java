package com.bank.account.service;

import com.bank.account.dto.CreateAccountRequest;
import com.bank.account.dto.TransferRequest;
import com.bank.account.dto.UpdateAccountRequest;
import com.bank.account.entity.Account;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    Account create(CreateAccountRequest req);
    List<Account> findAll();
    Account findByAccountNumber(String accountNumber);
    Account update(String number, UpdateAccountRequest req);
    void delete(String number);
    void credit(String number, BigDecimal amount);
    void debit(String number, BigDecimal amount);
    void transfer(TransferRequest req);
}
