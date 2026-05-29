package com.bank.digital.transaction.dto;

public class TransactionRequest {

    private String fromWallet;
    private String toWallet;
    private double amount;

    public TransactionRequest() {
    }

    public TransactionRequest(String fromWallet, String toWallet, double amount) {
        this.fromWallet = fromWallet;
        this.toWallet = toWallet;
        this.amount = amount;
    }

    public String getFromWallet() {
        return fromWallet;
    }

    public void setFromWallet(String fromWallet) {
        this.fromWallet = fromWallet;
    }

    public String getToWallet() {
        return toWallet;
    }

    public void setToWallet(String toWallet) {
        this.toWallet = toWallet;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}