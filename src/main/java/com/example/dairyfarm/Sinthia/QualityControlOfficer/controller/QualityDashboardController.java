package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class QualityDashboardController {

    public void launchBioSecurity() { openWindow("BioSecurityRecordView.fxml", "Bio-Security Panel"); }
    public void launchCorrective() { openWindow("CorrectiveActionView.fxml", "Corrective Actions"); }
    public void launchDefects() { openWindow("DefectsView.fxml", "Defect Tracking"); }
    public void launchInspection() { openWindow("InspectionView.fxml", "Inspection Entry"); }
    public void launchQualityReport() { openWindow("QualityReportView.fxml", "Quality Report"); }

    public void launchSamples() { openWindow("QualitySampleView.fxml", "Sample Logs"); }
    public void launchSanitation() { openWindow("SanitationLogView.fxml", "Sanitation Records"); }

    private void openWindow(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/dairyfarm/Sinthia/QualityControlOfficer/" + fxml));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}