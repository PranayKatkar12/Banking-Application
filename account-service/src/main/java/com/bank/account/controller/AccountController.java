package com.bank.account.controller;

import com.bank.account.dto.CreateAccountRequest;
import com.bank.account.dto.UpdateAccountRequest;
import com.bank.account.entity.Account;
import com.bank.account.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {
   private final AccountService accountService;

   @PostMapping
   public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest req){
       Account account = accountService.create(req);
       URI location = URI.create("api/accounts"+account.getAccountNumber());
       return ResponseEntity.created(location).body(account);
   }

   @GetMapping
   public ResponseEntity<List<Account>> findAllAccounts(){
      return ResponseEntity.ok(accountService.findAll());
   }

   @GetMapping("/{number}")
   public ResponseEntity<Account> find(@PathVariable("number") String accountNumber){
       return ResponseEntity.ok(accountService.findByAccountNumber(accountNumber));
   }

   @PutMapping("/{number}")
   public ResponseEntity<Account> updateAccount(@PathVariable("number") String accountNumber, @Valid @RequestBody UpdateAccountRequest req){
       return ResponseEntity.ok(accountService.update(accountNumber,req));
   }

   @DeleteMapping("/{number}")
   public ResponseEntity<String> deleteAccount(@PathVariable("number") String accountNumber){
       accountService.delete(accountNumber);
       return ResponseEntity.ok(accountNumber+ " Account Deleted Successfully.");
   }
}
