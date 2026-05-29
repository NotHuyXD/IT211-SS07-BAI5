package com.bank.digital.transaction.dto;

public class TransactionResponse {

    private String message;
    private String fromWallet;
    private String toWallet;
    private double amount;
    private String status;

    public TransactionResponse() {
    }

    public TransactionResponse(String message, String fromWallet, String toWallet, double amount, String status) {
        this.message = message;
        this.fromWallet = fromWallet;
        this.toWallet = toWallet;
        this.amount = amount;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public String getFromWallet() {
        return fromWallet;
    }

    public String getToWallet() {
        return toWallet;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }
}