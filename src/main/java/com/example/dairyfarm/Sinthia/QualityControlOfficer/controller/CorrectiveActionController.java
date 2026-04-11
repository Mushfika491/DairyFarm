package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.CorrectiveAction;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class CorrectiveActionController {
    @FXML private TableView<CorrectiveAction> actionTable;
    @FXML private TableColumn<CorrectiveAction, String> idCol, issueIdCol, assignedCol, statusCol;
    @FXML private TextField idField, issueIdField, assignedField;
    @FXML private ComboBox<String> statusCombo;
    @FXML private TextArea descArea;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("actionId"));
        issueIdCol.setCellValueFactory(new PropertyValueFactory<>("issueId"));
        assignedCol.setCellValueFactory(new PropertyValueFactory<>("assignedTo"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusCombo.getItems().addAll("Open", "In Progress", "Resolved");
        actionTable.setItems(QualityControlOfficer.correctiveActions);
    }

    @FXML
    void handleSave() {
        QualityControlOfficer.recordCorrectiveAction(idField.getText(), issueIdField.getText(),
                descArea.getText(), assignedField.getText(), statusCombo.getValue());
    }
}