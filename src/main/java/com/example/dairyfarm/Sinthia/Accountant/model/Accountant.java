package com.example.dairyfarm.Sinthia.Accountant.model;

import java.util.ArrayList;
import java.time.LocalDate;

public class Accountant {
    // Static storage for all data
    public static ArrayList<BudgetRequest> budgetRequests = new ArrayList<>();
    public static ArrayList<Bill> bills = new ArrayList<>();
    public static ArrayList<Transaction> transactions = new ArrayList<>();
    public static ArrayList<ResourceRequest> resourceRequests = new ArrayList<>();
    public static ArrayList<Salary> salaries = new ArrayList<>();
    public static ArrayList<SpecialOrder> specialOrders = new ArrayList<>();

    // Business Logic Methods
    public static void submitBudget(String id, String type, double amt, String purpose, LocalDate date) {
        budgetRequests.add(new BudgetRequest(id, type, amt, purpose, "Pending", date));
    }

    public static void createBill(String id, String supplier, double amt, LocalDate due) {
        bills.add(new Bill(id, supplier, amt, due, "Unpaid"));
    }

    public static void recordTransaction(String id, double amt, LocalDate date, String category) {
        transactions.add(new Transaction(id, amt, date, category));
    }

    public static void submitResourceRequest(String id, String type, String details, String status) {
        resourceRequests.add(new ResourceRequest(id, type, details, status));
    }

    public static void disburseSalary(String worker, String method, double amt) {
        salaries.add(new Salary(worker, method, amt));
    }

    public static void placeSpecialOrder(String id, String details, String status, String priority) {
        specialOrders.add(new SpecialOrder(id, details, status, priority));
    }
}