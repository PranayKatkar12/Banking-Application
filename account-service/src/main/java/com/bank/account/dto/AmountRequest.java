package com.bank.account.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AmountRequest {
    @NotNull
    @Positive
    @Digits(integer = 15, fraction = 2)
    private BigDecimal amount;
}
