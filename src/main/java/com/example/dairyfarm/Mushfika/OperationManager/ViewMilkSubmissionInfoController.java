package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public class ViewMilkSubmissionInfoController
{
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> filterSubmissionStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> submissionIdTableColumn;
    @javafx.fxml.FXML
    private DatePicker filterEndDateDatePicker;
    @javafx.fxml.FXML
    private DatePicker filterStartDateDatePicker;
    @javafx.fxml.FXML
    private TableView<MilkSubmission> submissionRecordTableView;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> statusTableColumn;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, Double> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> milkIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> unitTableColumn;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    ObservableList<MilkSubmission> submissionList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        filterSubmissionStatusComboBox.getItems().addAll("Confirmed","Pending","Rejected");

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
        a.setTitle("Error regarding Date Range");
        a.setContentText(message);
        a.showAndWait();
        errorMessageLabel.setText("Table couldn't load");
    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        submissionRecordTableView.getItems().clear();
        successMessageLabel.setText(null);
        errorMessageLabel.setText(null);

        submissionList = GenericFileManager.readAll(MilkSubmission.class, "milkSubmission.bin");

        LocalDate startDate = filterStartDateDatePicker.getValue();
        LocalDate endDate = filterEndDateDatePicker.getValue();
        String status = filterSubmissionStatusComboBox.getValue();

        //  Date validation (top priority)
        if (startDate == null) {
            if (endDate != null) {
                showError("Please enter a valid start date.");
                return;
            }
        }
        else {
            if (endDate == null) {
                showError("Please enter a valid end date.");
                return;
            }
            else {
                if (startDate.isAfter(endDate)) {
                    showError("Start date cannot be later than end date.");
                    return;
                }
            }
        }


        for (MilkSubmission ms : submissionList) {

            if (startDate == null && endDate == null) {// dates doesn't exist
                // Only status filter (or no filter)
                if (status == null) {
                    submissionRecordTableView.getItems().add(ms);
                } else {
                    if (status.equals(ms.getStatus())) {
                        submissionRecordTableView.getItems().add(ms);
                    }
                }

            } else { // dates exist
                if ((ms.getSupplyDate().isEqual(startDate) || ms.getSupplyDate().isAfter(startDate)) &&
                        (ms.getSupplyDate().isEqual(endDate) || ms.getSupplyDate().isBefore(endDate))) {

                    if (status == null) {
                        submissionRecordTableView.getItems().add(ms);
                    }
                    else {
                        if (status.equals(ms.getStatus())) {
                            submissionRecordTableView.getItems().add(ms);
                        }
                    }
                }
            }
        }

        successMessageLabel.setText("Table loaded successfully");

        //  Reset filters
        filterStartDateDatePicker.setValue(null);
        filterEndDateDatePicker.setValue(null);
        filterSubmissionStatusComboBox.setValue(null);

    }
}