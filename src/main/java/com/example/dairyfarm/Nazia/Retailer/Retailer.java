package com.example.dairyfarm.Nazia.Retailer;

import com.example.dairyfarm.Nazia.InventoryManager.InventoryManager;

import java.time.LocalDate;

public class Retailer extends InventoryManager {

    private String productName, milkType;
    private int quantity;

    public Retailer(String name, String phoneNo, String email, String address, String gender, String password, LocalDate dob, String productName, String milkType, int productId, int quantity, LocalDate expiryDate, String productName1, String milkType1, int quantity1) {
        super(name, phoneNo, email, address, gender, password, dob, productName, milkType, productId, quantity, expiryDate);
        this.productName = productName1;
        this.milkType = milkType1;
        this.quantity = quantity1;
    }

    @Override
    public String getProductName() {
        return productName;
    }

    @Override
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getMilkType() {
        return milkType;
    }

    public void setMilkType(String milkType) {
        this.milkType = milkType;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Retailer{" +
                "productName='" + productName + '\'' +
                ", milkType='" + milkType + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
