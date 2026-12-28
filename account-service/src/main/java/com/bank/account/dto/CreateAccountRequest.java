package com.bank.account.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateAccountRequest {
    @NotBlank
    private String holderName;

    @NotNull
    @PositiveOrZero
    @Digits(integer = 15, fraction = 2)
    private BigDecimal initialBalance;
}
