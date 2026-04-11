package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BudgetRequestController {
    @FXML private TextField budgetIdField, budgetTypeField, amountField;
    @FXML private DatePicker requestDatePicker;
    @FXML private TextArea purposeArea;

    @FXML
    void submitBudgetBtn(ActionEvent event) {
        Accountant.submitBudget(
                budgetIdField.getText(),
                budgetTypeField.getText(),
                Double.parseDouble(amountField.getText()),
                purposeArea.getText(),
                requestDatePicker.getValue()
        );
        System.out.println("Budget record added.");
    }
}