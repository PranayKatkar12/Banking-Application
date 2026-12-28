package com.bank.transaction.service.impl;

import com.bank.transaction.client.AccountClient;
import com.bank.transaction.dto.AmountRequest;
import com.bank.transaction.dto.MoneyRequest;
import com.bank.transaction.dto.TransferRequest;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.entity.TransactionType;
import com.bank.transaction.repository.TransactionRepository;
import com.bank.transaction.service.TransactionService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountClient accounts;

    @Override
    public Transaction deposit(MoneyRequest request) {
        var tx = new Transaction(TransactionType.DEPOSIT, null, request.getAccountNumber(), request.getAmount());

        return execute(tx, () -> accounts.credit(
                request.getAccountNumber(), new AmountRequest(request.getAmount())
        ));
    }

    @Override
    public Transaction withdraw(MoneyRequest request) {
        var tx = new Transaction(TransactionType.WITHDRAWAL,
                request.getAccountNumber(), null, request.getAmount());

        return execute(tx, () -> accounts.debit(
                request.getAccountNumber(), new AmountRequest(request.getAmount())
        ));
    }

    @Override
    public Transaction transfer(TransferRequest request) {
        var tx = new Transaction(TransactionType.TRANSFER,
                request.getFromAccount(), request.getToAccount(), request.getAmount());

        return execute(tx, () -> accounts.transfer(request));
    }

    @Override
    public List<Transaction> history(String number) {
        return transactionRepository.findByFromAccountOrToAccountOrderByCreatedAtDesc(number, number);
    }

    private Transaction execute(Transaction tx, Runnable call){
        tx = transactionRepository.save(tx);

        try {
            call.run();
            tx.succeed();
        }catch (FeignException.FeignClientException e){
            tx.fail("Rejected with status "+e.status());
            transactionRepository.save(tx);
            throw new ResponseStatusException(HttpStatusCode.valueOf(e.status()), "Transaction Failed");
        }catch (FeignException e){
            //Outcome unknown, so the record stays pending
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Account Service error. Check Transaction "+ tx.getId()+" before retrying");
        }

        return transactionRepository.save(tx);
    }
}
