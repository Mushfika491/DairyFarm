package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.SanitationLog;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDateTime;

public class SanitationLogController {
    @FXML private TableView<SanitationLog> logTable;
    @FXML private TableColumn<SanitationLog, String> logIdCol, methodCol, areaCol;
    @FXML private TextField logIdField, methodField, areaField, userField;

    @FXML
    public void initialize() {
        logIdCol.setCellValueFactory(new PropertyValueFactory<>("logId"));
        methodCol.setCellValueFactory(new PropertyValueFactory<>("cleaningMethod"));
        areaCol.setCellValueFactory(new PropertyValueFactory<>("area"));
        logTable.setItems(QualityControlOfficer.sanitationLogs);
    }

    @FXML
    void saveLog() {
        QualityControlOfficer.addSanitationLog(
                logIdField.getText(),
                methodField.getText(),
                areaField.getText(),
                userField.getText(),
                LocalDateTime.now()
        );
        System.out.println("Sanitation Log recorded at: " + LocalDateTime.now());
    }
}