package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.Accountant.model.Accountant;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SpecialOrderController {
    @FXML private TextField orderIdField;
    @FXML private TextField orderDetailsField;
    @FXML private ComboBox<String> resourceStatusBox;
    @FXML private ComboBox<String> orderPriorityBox;

    @FXML
    public void initialize() {
        resourceStatusBox.getItems().addAll("Pending", "Received", "In Transit");
        orderPriorityBox.getItems().addAll("Low", "Medium", "High", "Critical");
    }


    @FXML
    void handlePlaceOrder(ActionEvent event) {
        String id = orderIdField.getText();
        String details = orderDetailsField.getText();
        String status = resourceStatusBox.getValue();
        String priority = orderPriorityBox.getValue();

        if (id.isEmpty() || details.isEmpty() || status == null || priority == null) {
            showAlert("Input Error", "Please fill in all fields before placing an order.");
            return;
        }

        Accountant.placeSpecialOrder(id, details, status, priority);

        System.out.println("Special Order placed successfully: " + id);
        showAlert("Success", "Special Order " + id + " has been recorded.");
        clearFields();
    }

    private void clearFields() {
        orderIdField.clear();
        orderDetailsField.clear();
        resourceStatusBox.getSelectionModel().clearSelection();
        orderPriorityBox.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}