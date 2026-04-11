package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ConfirmOrRejectPendingMilkSubmissionStatusController
{
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,Double> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> milkIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn <MilkSubmission,String>submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> unitTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> selectStatusComboBox;
    @javafx.fxml.FXML
    private TableView<MilkSubmission> submissionRecordTableView;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    ObservableList<MilkSubmission> submissionList = FXCollections.observableArrayList();
    ObservableList<MilkSubmission> submissionList2 = FXCollections.observableArrayList();


    @javafx.fxml.FXML
    public void initialize() {
        selectStatusComboBox.getItems().addAll("Confirmed", "Rejected");

        supplyDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("supplyDate"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkType"));
        submissionIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        milkIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkId"));
        unitTableColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));
    }

    private void showError(String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(message);
        a.showAndWait();
        errorMessageLabel.setText("Update status failed");
    }

    @javafx.fxml.FXML
    public void updateStatusButtonOnAction(ActionEvent actionEvent) {
        errorMessageLabel.setText(null);
        successMessageLabel.setText(null);

        MilkSubmission selectedItem = submissionRecordTableView.getSelectionModel().getSelectedItem();
        String status = selectStatusComboBox.getValue();

        if (selectedItem == null){
            showError("Please select an item first");
            return;
        }
        if (status == null){
            showError("Please select status");
            return;
        }
        submissionList2 = GenericFileManager.readAll(MilkSubmission.class,"milkSubmission.bin");

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Update status Confirmation");
        alert.setContentText("Are you sure you want to update this milk submission status?");

        if (alert.showAndWait().isPresent()){
            for (MilkSubmission ms : submissionList2){
                if (ms.getStatus().equals(selectedItem.getStatus())){
                    ms.setStatus(status);

                    Alert a = new Alert(Alert.AlertType.INFORMATION);
                    a.setTitle("Updated Information");
                    a.setContentText(ms.toString());
                    a.showAndWait();

                    submissionRecordTableView.getItems().remove(ms);
                    successMessageLabel.setText("Updated status successfully to " + status);
                    break;
                }
            }
        }
        GenericFileManager.writeAll(submissionList2,"milkSubmission.bin");
//        GenericFileManager.writeAll(submissionList2,"milkSubmission.txt");



    }

    @javafx.fxml.FXML
    public void loadTableOnAction(ActionEvent actionEvent) {
        submissionRecordTableView.getItems().clear();
        submissionList = GenericFileManager.readAll(MilkSubmission.class,"milkSubmission.bin");
        for (MilkSubmission ms : submissionList){
            if (ms.getStatus().equals("Pending")){
                submissionRecordTableView.getItems().add(ms);
            }
        }
        successMessageLabel.setText("Table loaded with status 'Pending'.");
    }
}