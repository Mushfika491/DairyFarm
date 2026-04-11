package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CancelMilkSubmissionController
{

    ObservableList<MilkSubmission> submissionsList = FXCollections.observableArrayList();
    @javafx.fxml.FXML
    private TableView<MilkSubmission> submissonRecordTableView;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, Double> milkQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> submissionStatusTableColumn;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        supplyDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("supplyDate"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkType"));
        milkQuantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        submissionIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
        submissionStatusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    @javafx.fxml.FXML
    public void cancelButtonOnAction(ActionEvent actionEvent) {
        MilkSubmission selectedSubmission = submissonRecordTableView.getSelectionModel().getSelectedItem();

        if (selectedSubmission == null){
            errorMessageLabel.setText("Please select a milk submission record first");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Submission Cancel Confirmation");
        alert.setContentText("Are you sure you want to cancel this milk submission record?");

        if (alert.showAndWait().isPresent()){
            submissionsList.remove(selectedSubmission);
            submissonRecordTableView.getItems().remove(selectedSubmission);
            GenericFileManager.writeAll(submissionsList,"milkSubmission.bin");
            successMessageLabel.setText("Selected milk submission record deleted successfully");
        }



    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        submissonRecordTableView.getItems().clear();

        submissionsList = GenericFileManager.readAll(MilkSubmission.class, "milkSubmission.bin");
        submissonRecordTableView.getItems().addAll(submissionsList);


    }

}