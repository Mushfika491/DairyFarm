package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class InspectionController {
    @FXML private TextField inspectionIdField, areaField;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> statusCombo;
    @FXML private TextArea findingsArea;

    @FXML
    public void initialize() {
        // Implementation for saving inspection
    }

    @FXML
    void handleSave() {
        QualityControlOfficer.addInspection(
                inspectionIdField.getText(),
                datePicker.getValue(),
                "Officer Name",
                statusCombo.getValue(),
                findingsArea.getText()
        );
    }
}