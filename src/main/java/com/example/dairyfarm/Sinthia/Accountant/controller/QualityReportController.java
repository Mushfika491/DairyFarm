package com.example.dairyfarm.Sinthia.Accountant.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class QualityReportController {
    @FXML private TextField reportIdField, productNameField;
    @FXML private TextArea testResultsArea, conclusionArea;
    @FXML private ComboBox<String> approvalStatusBox;

    @FXML
    public void initialize() {
        approvalStatusBox.getItems().addAll("Approved", "Rejected");
    }

    @FXML
    void generateReport() {
        QualityControlOfficer.submitQualityReport(
                reportIdField.getText(),
                productNameField.getText(),
                testResultsArea.getText(),
                conclusionArea.getText(),
                approvalStatusBox.getValue()
        );
    }
}