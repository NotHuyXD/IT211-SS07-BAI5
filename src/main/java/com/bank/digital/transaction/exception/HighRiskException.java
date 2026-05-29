package com.bank.digital.transaction.exception;

public class HighRiskException extends RuntimeException {

    public HighRiskException(String message) {
        super(message);
    }
}