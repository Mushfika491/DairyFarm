package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualitySample;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class QualitySampleController {
    @FXML private TableView<QualitySample> sampleTable;
    @FXML private TableColumn<QualitySample, String> idCol, typeCol, resultCol, statusCol;
    @FXML private TextField idField, typeField, resultField;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> statusCombo;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("sampleId"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        resultCol.setCellValueFactory(new PropertyValueFactory<>("result"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusCombo.getItems().addAll("High Quality", "Standard", "Low Quality");
        sampleTable.setItems(QualityControlOfficer.samples);
    }

    @FXML
    void handleSave() {
        QualityControlOfficer.addQualitySample(idField.getText(), typeField.getText(),
                datePicker.getValue(), resultField.getText(), statusCombo.getValue());
    }
}