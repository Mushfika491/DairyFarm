package com.example.dairyfarm.Mushfika.DairyFarmer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.time.LocalDate;

public class CancelMilkSubmissionController
{
    @javafx.fxml.FXML
    private TableView<DairyFarmer> submissonRecordTableView;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, Float> milkQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> submissionStatusTableColumn;
    @javafx.fxml.FXML
    private Label messageLable;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
    }
}