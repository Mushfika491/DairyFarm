package com.example.dairyfarm.Mushfika;

import java.io.Serializable;
import java.util.Random;

public class Milk implements Serializable {
   private String milkId, milkType;
   private double quantity;
   private static final String unit = "Litre(L)";

    public Milk(String milkType, double quantity) {
        this.setMilkId(this.generateMilkId());
        this.milkType = milkType;
        this.quantity = quantity;

    }

    public String getMilkId() {
        return milkId;
    }

    public void setMilkId(String milkId) {
        this.milkId = milkId;
    }

    public String getMilkType() {
        return milkType;
    }

    public void setMilkType(String milkType) {
        this.milkType = milkType;
    }

    public String getUnit() {
        return unit;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public String generateMilkId(){
        Random random = new Random();
        String id = Integer.toString(random.nextInt(10,99));
        return "M-" + id;
    }

    @Override
    public String toString() {
        return
                "MilkId = " + milkId + "\n" +
                "milkType = " + milkType + "\n" + "Quantity = " + quantity + "\n" +
                "Unit = " + unit
                ;
    }
}
