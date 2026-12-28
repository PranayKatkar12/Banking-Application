package com.bank.account.service.impl;

import com.bank.account.dto.CreateAccountRequest;
import com.bank.account.dto.TransferRequest;
import com.bank.account.dto.UpdateAccountRequest;
import com.bank.account.entity.Account;
import com.bank.account.exception.AccountNotFoundException;
import com.bank.account.exception.BusinessException;
import com.bank.account.repository.AccountRepository;
import com.bank.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    @Override
    public Account create(CreateAccountRequest req) {
        String accountNumber = "AC" + UUID.randomUUID().toString().replace("-", "")
                .substring(0, 12).toUpperCase();

        Account account = new Account(accountNumber, req.getHolderName(), req.getInitialBalance());
        return accountRepository.save(account);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Account findByAccountNumber(String accountNumber) {
        return lock(accountNumber);
    }

    @Override
    public Account update(String number, UpdateAccountRequest req) {
        Account account = lock(number);
        account.setHolderName(req.getHolderName());
        return account;
    }

    @Override
    public void delete(String number) {
        Account account = lock(number);

        if (account.getBalance().signum() != 0){
            throw new BusinessException("Balance must be zero to close the account");
        }

        accountRepository.delete(account);
    }

    @Override
    public void credit(String number, BigDecimal amount) {
        lock(number).credit(amount);
    }

    @Override
    public void debit(String number, BigDecimal amount) {
        lock(number).debit(amount);
    }

    @Override
    public void transfer(TransferRequest req) {
        String from = req.getFromAccount();
        String to = req.getToAccount();

        if (from.equalsIgnoreCase(to)){
            throw new BusinessException("Accounts must be different");
        }

        boolean fromFirst = from.compareToIgnoreCase(to) < 0;
        Account first = lock(fromFirst ? from : to);
        Account second = lock(fromFirst ? to : from);

        (fromFirst ? first : second).debit(req.getAmount());
        (fromFirst ? second : first).credit(req.getAmount());
    }

    private Account lock(String accountNumber){
       return accountRepository.findForUpdate(accountNumber).orElseThrow(() -> new AccountNotFoundException(accountNumber + " NOT Found!"));
    }
}
