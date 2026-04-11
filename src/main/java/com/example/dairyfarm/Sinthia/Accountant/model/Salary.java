package com.example.dairyfarm.Sinthia.Accountant.model;

public class Salary {
    private String workerName;
    private String paymentMethod;
    private double amount;

    public Salary(String workerName, String paymentMethod, double amount) {
        this.workerName = workerName;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    public String getWorkerName() { return workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}