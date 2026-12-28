package com.bank.account.controller;

import com.bank.account.dto.AmountRequest;
import com.bank.account.dto.TransferRequest;
import com.bank.account.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/accounts")
public class InternalAccountController {
    private final AccountService accountService;

    @PostMapping("/{number}/credit")
    public ResponseEntity<String> credit(@PathVariable("number") String accountNumber,
                                         @Valid @RequestBody AmountRequest req){

        BigDecimal amount = req.getAmount();
        accountService.credit(accountNumber, req.getAmount());

        return ResponseEntity.ok(amount + " Credited Successfully.");
    }

    @PostMapping("/{number}/debit")
    public ResponseEntity<String> debit(@PathVariable("number") String accountNumber,
                                        @Valid @RequestBody AmountRequest req){

        BigDecimal amount = req.getAmount();
        accountService.debit(accountNumber, amount);

        return ResponseEntity.ok(amount + " Debited Successfully.");
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@Valid @RequestBody TransferRequest req){
        accountService.transfer(req);
        return ResponseEntity.ok().build();
    }
}
