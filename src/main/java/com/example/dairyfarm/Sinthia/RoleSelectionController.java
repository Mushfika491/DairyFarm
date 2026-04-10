package com.example.dairyfarm.Sinthia;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RoleSelectionController {

    @FXML
    void openAccountantMenu() {
        loadDashboard("/com/example/dairyfarm/Sinthia/Accountant/AccountantDashboard.fxml", "Accountant Main Menu");
    }

    @FXML
    void openQualityMenu() {
        loadDashboard("/com/example/dairyfarm/Sinthia/QualityControlOfficer/QualityDashboard.fxml", "Quality Control Main Menu");
    }

    private void loadDashboard(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}