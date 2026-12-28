package com.bank.account.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String insufficientBalance) {
        super(insufficientBalance);
    }
}
