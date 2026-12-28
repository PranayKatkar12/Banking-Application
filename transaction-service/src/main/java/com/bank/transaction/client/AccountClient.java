package com.bank.transaction.client;

import com.bank.transaction.dto.AmountRequest;
import com.bank.transaction.dto.TransferRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service", path = "/internal/accounts")
public interface AccountClient {

    @PostMapping("/{number}/credit")
    void credit(@PathVariable("number") String accountNumber,
                @RequestBody AmountRequest request);

    @PostMapping("/{number}/debit")
    void debit(@PathVariable("number") String accountNumber,
               @RequestBody AmountRequest request);

    @PostMapping("/transfer")
    void transfer(@RequestBody TransferRequest request);
}
