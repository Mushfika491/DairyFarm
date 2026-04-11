package com.example.dairyfarm.Nazia.InventoryManager;

import com.example.dairyfarm.User;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Random;

public class InventoryManager implements Serializable {
    private String productName, milkType;
    private int productId, quantity;
    private LocalDate expiryDate;
    private float price;

    public InventoryManager(String productName, String milkType, int productId, int quantity, LocalDate expiryDate, float price) {
        this.productName = productName;
        this.milkType = milkType;
        this.productId = productId;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getMilkType() {
        return milkType;
    }

    public void setMilkType(String milkType) {
        this.milkType = milkType;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
