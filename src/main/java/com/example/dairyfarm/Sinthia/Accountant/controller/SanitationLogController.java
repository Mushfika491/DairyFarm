package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDateTime;

public class SanitationLogController {
    @FXML private TextField logIdField, methodField, areaField, userField;

    @FXML
    public void initialize() {}

    @FXML
    void saveLog() {
        QualityControlOfficer.addSanitationLog(
                logIdField.getText(),
                methodField.getText(),
                areaField.getText(),
                userField.getText(),
                LocalDateTime.now() // Captures current time
        );
    }
}