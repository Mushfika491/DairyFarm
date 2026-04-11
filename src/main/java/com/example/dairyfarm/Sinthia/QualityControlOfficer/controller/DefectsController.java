package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.Defect;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class DefectsController {
    @FXML private TableView<Defect> defectTable;
    @FXML private TableColumn<Defect, String> idCol, typeCol, severityCol;
    @FXML private TextField idField, typeField;
    @FXML private ComboBox<String> severityCombo;
    @FXML private TextArea descArea;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("defectId"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        severityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));

        severityCombo.getItems().addAll("Low", "Medium", "High", "Critical");
        defectTable.setItems(QualityControlOfficer.defects);
    }

    @FXML
    void handleSave() {
        QualityControlOfficer.logDefect(idField.getText(), typeField.getText(),
                severityCombo.getValue(), descArea.getText());
    }
}