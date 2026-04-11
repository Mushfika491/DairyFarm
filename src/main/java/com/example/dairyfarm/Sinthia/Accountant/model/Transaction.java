package com.example.dairyfarm.Sinthia.Accountant.model;
import java.time.LocalDate;

public class Transaction {
    private String transactionId;
    private double amount;
    private LocalDate date;
    private String category;

    public Transaction(String transactionId, double amount, LocalDate date, String category) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}