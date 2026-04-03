package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.User;

import java.time.LocalDate;
import java.util.Random;

public class OperationManager extends User {

    public OperationManager(String name, String phoneNo, String email, String address, String gender, String password, LocalDate dob) {
        super(name, phoneNo, email, address, gender, password, dob);
    }

    @Override
    public String generateId() {
        Random random = new Random();
        String id = Integer.toString(random.nextInt(1000,9999));
        return id;

    }
}
