package com.example.dairyfarm.Mushfika.DairyFarmer;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ModifySubmittedDataController
{
    @javafx.fxml.FXML
    private TextField milkQualityTextField;
    @javafx.fxml.FXML
    private Label submittedSupplyDataRecordLabel;
    @javafx.fxml.FXML
    private ComboBox<String> milkTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker supplyDateDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void updateButtonOnAction(ActionEvent actionEvent) {
    }
}