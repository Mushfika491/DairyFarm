package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.AppLauncherClass;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ModifySubmittedDataController
{
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private TableView<MilkSubmission> submissionListTableView;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, Double> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> milkIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> typeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, String> unitTableColumn;
    @javafx.fxml.FXML
    private Button loadTableButton;
    @javafx.fxml.FXML
    private Label messageLabel;

    ObservableList<MilkSubmission> milkSubmissionsList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        supplyDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("supplyDate"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        milkIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkId"));
        typeTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkType"));
        submissionIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
        unitTableColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));


    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        submissionListTableView.getItems().clear();

        milkSubmissionsList = GenericFileManager.readAll(MilkSubmission.class, "milkSubmission.bin");
        submissionListTableView.getItems().addAll(milkSubmissionsList);

    }

    @javafx.fxml.FXML
    public void modifyButtonOnAction(ActionEvent actionEvent) throws IOException {
        MilkSubmission selectedMilkSubmission = submissionListTableView.getSelectionModel().getSelectedItem();

        if (selectedMilkSubmission == null){
            messageLabel.setText("Please select a milk selection record first");
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/DairyFarmer/ModifyMilkSubmittedDataSecond.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        ModifyMilkSubmittedDataSecondController nextController = fxmlLoader.getController();
        nextController.milkSubmissionToUpdate = selectedMilkSubmission;
        nextController.setMilkSubmissionInfo();

        Stage stage = (Stage) loadTableButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();

    }
}