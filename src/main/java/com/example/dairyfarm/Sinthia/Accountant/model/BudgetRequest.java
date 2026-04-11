package com.example.dairyfarm.Sinthia.Accountant.model;
import java.time.LocalDate;

public class BudgetRequest {
    private String budgetId;
    private String type;
    private double amount;
    private String purpose;
    private String status;
    private LocalDate requestDate;

    public BudgetRequest(String budgetId, String type, double amount, String purpose, String status, LocalDate requestDate) {
        this.budgetId = budgetId;
        this.type = type;
        this.amount = amount;
        this.purpose = purpose;
        this.status = status;
        this.requestDate = requestDate;
    }

    public String getBudgetId() { return budgetId; }
    public void setBudgetId(String budgetId) { this.budgetId = budgetId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }
}