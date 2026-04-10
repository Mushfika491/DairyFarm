package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class QualityReportController {
    @FXML private TextField reportIdField, productNameField, qualityScoreField;
    @FXML private TextArea summaryArea;
    @FXML private ComboBox<String> approvalStatusBox;

    @FXML
    public void initialize() {
        approvalStatusBox.getItems().addAll("Approved", "Rejected", "Under Review");
    }

    @FXML
    void handleGenerateReport() {
        QualityControlOfficer.submitQualityReport(
                reportIdField.getText(),
                productNameField.getText(),
                qualityScoreField.getText(),
                summaryArea.getText(),
                approvalStatusBox.getValue()
        );
        System.out.println("Quality Report Generated and added to the list.");
    }
}