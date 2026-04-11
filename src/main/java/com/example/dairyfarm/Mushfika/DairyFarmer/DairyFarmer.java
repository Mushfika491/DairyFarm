package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.User;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Random;

public class DairyFarmer extends User implements Serializable {
    private String farmerStatus, backAccountNumber, assignedRateCategory;


    public DairyFarmer(String name, String phoneNo, String email, String address, String gender, String password, LocalDate dob) {
        super(name, phoneNo, email, address, gender, password, dob);
        this.farmerStatus = "Pending";
        this.setId(this.generateId());
    }

    public DairyFarmer(String name, String phoneNo, String email, String address, String gender, String password, LocalDate dob, String farmerStatus, String assignedRateCategory) {
        super(name, phoneNo, email, address, gender, password, dob);
        this.farmerStatus = farmerStatus;
        this.setBackAccountNumber(this.generateBankAccount());
        this.assignedRateCategory = assignedRateCategory;
        this.setId(this.generateId());
    }

    public DairyFarmer(String id,String name, String phoneNo, String email, String address, String gender, String password, LocalDate dob, String farmerStatus, String backAccountNumber, String assignedRateCategory) {
        super(name, phoneNo, email, address, gender, password, dob);
        this.setId(id);
        this.farmerStatus = farmerStatus;
        this.backAccountNumber = backAccountNumber;
        this.assignedRateCategory = assignedRateCategory;
    }

    public String getFarmerStatus() {
        return farmerStatus;
    }

    public void setFarmerStatus(String farmerStatus) {
        this.farmerStatus = farmerStatus;
    }

    public String getBackAccountNumber() {
        return backAccountNumber;
    }

    public void setBackAccountNumber(String backAccountNumber) {
        this.backAccountNumber = backAccountNumber;
    }

    public String getAssignedRateCategory() {
        return assignedRateCategory;
    }

    public void setAssignedRateCategory(String assignedRateCategory) {
        this.assignedRateCategory = assignedRateCategory;
    }

    @Override
    public String toString() {
        return "DairyFarmer : " + "\n" + super.toString() + "\n" +
                "FarmerStatus = " + farmerStatus + "\n" +
                "BackAccountNumber = " + backAccountNumber + "\n" +
                "AssignedRateCategory = " + assignedRateCategory;
    }

    @Override
    public String generateId() {
        Random random = new Random();
        String id = Integer.toString(random.nextInt(1000000,9999999));
        return id;
    }

    public String generateBankAccount(){
        Random random = new Random();
        String bankAc = Integer.toString(random.nextInt(1000000,9999999));
        return bankAc + "123456" ;
    }






}
