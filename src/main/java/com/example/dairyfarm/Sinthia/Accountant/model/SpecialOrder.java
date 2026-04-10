package com.example.dairyfarm.Sinthia.Accountant.model;

public class SpecialOrder {
    private String orderId;
    private String orderDetails;
    private String status;
    private String priority;

    public SpecialOrder(String orderId, String orderDetails, String status, String priority) {
        this.orderId = orderId;
        this.orderDetails = orderDetails;
        this.status = status;
        this.priority = priority;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getOrderDetails() { return orderDetails; }
    public void setOrderDetails(String orderDetails) { this.orderDetails = orderDetails; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}