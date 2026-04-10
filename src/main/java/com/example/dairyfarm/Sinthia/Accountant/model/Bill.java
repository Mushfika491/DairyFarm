package com.example.dairyfarm.Sinthia.Accountant.model;
import java.time.LocalDate;

public class Bill {
    private String billId;
    private String supplierName;
    private double amount;
    private LocalDate dueDate;
    private String status;

    public Bill(String billId, String supplierName, double amount, LocalDate dueDate, String status) {
        this.billId = billId;
        this.supplierName = supplierName;
        this.amount = amount;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}