package com.example.dairyfarm.Mushfika.DairyFarmer;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewMilkSubmissionHistoryController
{
    @javafx.fxml.FXML
    private TableColumn supplyDateTableColumn;
    @javafx.fxml.FXML
    private ComboBox filterSubmissionStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn milkQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn submissionIdTableColumn;
    @javafx.fxml.FXML
    private DatePicker filterEndDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn submissionStatusTableColumn;
    @javafx.fxml.FXML
    private DatePicker filterStartDateDatePicker;
    @javafx.fxml.FXML
    private TableView submissionRecordTableView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
    }
}