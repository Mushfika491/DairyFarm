package com.example.dairyfarm.Nazia.Retailer;

import com.example.dairyfarm.Nazia.InventoryManager.InventoryManager;

import java.io.Serializable;
import java.time.LocalDate;

public class Retailer extends InventoryManager implements Serializable {

    private String productName, milkType;
    private int quantity;

    public Retailer(String productName, String milkType, int productId, int quantity, LocalDate expiryDate, float price, String productName1, String milkType1, int quantity1) {
        super(productName, milkType, productId, quantity, expiryDate, price);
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

    @Override
    public String getMilkType() {
        return milkType;
    }

    @Override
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
}
