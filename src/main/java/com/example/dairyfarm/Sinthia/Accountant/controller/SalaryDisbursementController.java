package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SalaryDisbursementController {
    @FXML private TextField workerField, salaryAmountField;
    @FXML private ComboBox<String> paymentMethodBox;
    @FXML private Button paySalaryBtn;

    @FXML
    public void initialize() {
        paymentMethodBox.getItems().addAll("Bank", "Cash", "Mobile Pay");
        paySalaryBtn.setOnAction(e -> {
            Accountant.disburseSalary(
                    workerField.getText(),
                    paymentMethodBox.getValue(),
                    Double.parseDouble(salaryAmountField.getText())
            );
        });
    }
}