package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;

public class DeleteDairyFarmerAccountController
{
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> idTableColumn;
    @javafx.fxml.FXML
    private TableView<DairyFarmer> farmerListTableView;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> nameTableColumn;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> assignedRateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> phoneNoTableColumn;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    ObservableList<DairyFarmer> farmerList =  FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        nameTableColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        phoneNoTableColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNo"));
        assignedRateTableColumn.setCellValueFactory(new PropertyValueFactory<>("assignedRateCategory"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("farmerStatus"));

    }

    @javafx.fxml.FXML
    public void deleteButtonOnAction(ActionEvent actionEvent) {

        DairyFarmer selectedFarmer = farmerListTableView.getSelectionModel().getSelectedItem();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Farmer Account Delete Confirmation");
        alert.setContentText("Are you sure you want to delete this farmer account?");

        if(alert.showAndWait().isPresent()){
            for (DairyFarmer df : farmerList){
                if (selectedFarmer.equals(df)){
                    farmerList.remove(df);
                    successMessageLabel.setText("Farmer account deleted successfully");
                }
            }
        }

        File file1 = new File("farmer.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;

        File file2 = new File("farmer.txt");
        FileWriter fw;

        try{
            fos = new FileOutputStream(file1);
            oos = new ObjectOutputStream(fos);
            fw = new FileWriter(file2);
            for (DairyFarmer df: farmerList){
                oos.writeObject(df);
                fw.write(df.toString());

            }
            oos.close();
            fw.close();
        }

        catch (Exception e) {
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        farmerListTableView.getItems().clear();
        File file1 = new File("farmer.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try{
            fis = new FileInputStream(file1);
            ois = new ObjectInputStream(fis);
            while (true){
                try {
                    DairyFarmer dairyFarmer = (DairyFarmer) ois.readObject();
                    farmerListTableView.getItems().add(dairyFarmer);
                    farmerList.add(dairyFarmer);

                }
                catch (EOFException e){
                    break;
                }
            }

            ois.close();
        }
        catch(Exception e){
            e.printStackTrace();
        }




    }
}