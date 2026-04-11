package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class DownloadMilkSupplySummaryController
{
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission, LocalDate> supplyDateTableColumn;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,Double> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> milkIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> submissionIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<MilkSubmission,String> unitTableColumn;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private TableView<MilkSubmission> submissionRecordTableView;

    ObservableList<MilkSubmission> submissionList = FXCollections.observableArrayList();
    ObservableList<MilkSubmission> submissionList2 = FXCollections.observableArrayList();


    @javafx.fxml.FXML
    public void initialize() {
        supplyDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("supplyDate"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkType"));
        submissionIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("submissionId"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        milkIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("milkId"));
        unitTableColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));
    }

    @javafx.fxml.FXML
    public void downloadButtonOnAction(ActionEvent actionEvent) {
        File f = new File("milkSubmission.bin");
        FileInputStream fis;
        ObjectInputStream ois;
        try {
            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);
            while (true) {
                try {
                    MilkSubmission ms = (MilkSubmission) ois.readObject();
                    submissionList2.add(ms);
                }
                catch (EOFException e) {
                    break;
                }
            }
            ois.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        File file1 = new File("MilkSubmissionSummaryDownload.txt");
        try{
            FileWriter fw = new FileWriter(file1);
            for (MilkSubmission milkSubmission : submissionList2){
                fw.write(milkSubmission.toString());
            }
            fw.close();
            successMessageLabel.setText("Milk supply summary downloaded successfully.");
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        successMessageLabel.setText(null);
        errorMessageLabel.setText(null);

        submissionRecordTableView.getItems().clear();
        submissionList = GenericFileManager.readAll(MilkSubmission.class,"milkSubmission.bin");
        submissionRecordTableView.getItems().addAll(submissionList);
        successMessageLabel.setText("Table loaded successfully");
    }
}