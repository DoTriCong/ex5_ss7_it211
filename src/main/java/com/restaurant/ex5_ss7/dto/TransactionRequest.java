package com.restaurant.ex5_ss7.dto;

public class TransactionRequest {

    private String walletAddress;
    private double amount;

    public TransactionRequest() {
    }

    public TransactionRequest(String walletAddress, double amount) {
        this.walletAddress = walletAddress;
        this.amount = amount;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}