package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.Inspection;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class InspectionController {
    @FXML private TableView<Inspection> inspectionTable;
    @FXML private TableColumn<Inspection, String> idCol, dateCol, areaCol, statusCol;
    @FXML private TextField idField, areaField;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> statusCombo;
    @FXML private TextArea findingsArea;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("inspectionId"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        areaCol.setCellValueFactory(new PropertyValueFactory<>("area"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        inspectionTable.setItems(QualityControlOfficer.inspections);
        statusCombo.getItems().addAll("Passed", "Failed", "Pending");
    }

    @FXML
    void saveInspection() {
        QualityControlOfficer.addInspection(idField.getText(), datePicker.getValue(),
                areaField.getText(), statusCombo.getValue(), findingsArea.getText());
    }
}