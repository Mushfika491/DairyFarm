package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PayBillController {
    @FXML private TextField billIdField, supplierField, billAmountField;
    @FXML private DatePicker dueDatePicker;

    @FXML
    void createBillBtn(ActionEvent event) {
        Accountant.createBill(
                billIdField.getText(),
                supplierField.getText(),
                Double.parseDouble(billAmountField.getText()),
                dueDatePicker.getValue()
        );
        System.out.println("Bill record created.");
    }
}