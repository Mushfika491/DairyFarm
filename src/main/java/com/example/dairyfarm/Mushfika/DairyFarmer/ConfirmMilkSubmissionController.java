package com.example.dairyfarm.Mushfika.DairyFarmer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ConfirmMilkSubmissionController
{
    @javafx.fxml.FXML
    private TableView submissonRecordTableView;
    @javafx.fxml.FXML
    private TableColumn supplyDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn milkQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn submissionStatusTableColumn;
    @javafx.fxml.FXML
    private Label messageLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ConfirmButtonOnAction(ActionEvent actionEvent) {
    }
}