package com.example.dairyfarm.Sinthia.QualityControlOfficer.controller;

import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.BioSecurityRecord;
import com.example.dairyfarm.Sinthia.QualityControlOfficer.model.QualityControlOfficer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class BioSecurityRecordController {
    @FXML private TableView<BioSecurityRecord> bioTable;
    @FXML private TableColumn<BioSecurityRecord, String> idCol, dateCol, officerCol, protocolCol;
    @FXML private TextField idField, officerField, protocolField;
    @FXML private DatePicker datePicker;
    @FXML private TextArea obsArea;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("recordDate"));
        officerCol.setCellValueFactory(new PropertyValueFactory<>("officerName"));
        protocolCol.setCellValueFactory(new PropertyValueFactory<>("protocol"));
        bioTable.setItems(QualityControlOfficer.bioRecords);
    }

    @FXML
    void handleSave() {
        QualityControlOfficer.addBioSecurityRecord(idField.getText(), datePicker.getValue(),
                officerField.getText(), protocolField.getText(), obsArea.getText());
    }
}