package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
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

        if (selectedFarmer == null) {
            errorMessageLabel.setText("Please select a farmer first");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Farmer Account Delete Confirmation");
        alert.setContentText("Are you sure you want to delete this farmer account?");

        if(alert.showAndWait().get() == ButtonType.OK){
            farmerList.remove(selectedFarmer);
            farmerListTableView.getItems().remove(selectedFarmer);
            successMessageLabel.setText("Farmer account deleted successfully");
//            for (DairyFarmer df : farmerList){
//                if (selectedFarmer.equals(df)){
//                    farmerList.remove(df);
//                    farmerListTableView.getItems().remove(df);
//                    successMessageLabel.setText("Farmer account deleted successfully");
//                }  #### ConcurrentModificationException ###

            File file1 = new File("farmer.bin");
            File file2 = new File("farmer.txt");

            FileOutputStream fos;
            ObjectOutputStream oos = null ;

            FileWriter fw = null;

            try{
                fos = new FileOutputStream(file1);
                oos = new ObjectOutputStream(fos);
                fw = new FileWriter(file2);
                for (DairyFarmer df1: farmerList){
                    oos.writeObject(df1);
                    fw.write(df1.toString()  + "\n\n");
                }
            }

            catch (Exception e) {
                e.printStackTrace();
            }

            finally {
                try {
                    if (oos != null) oos.close();
                    if (fw != null) fw.close();
                }
                catch (Exception e){
                    e.printStackTrace();
                }
            }

        }
    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        farmerListTableView.getItems().clear();

        File file1 = new File("farmer.bin");
        FileInputStream fis;
        ObjectInputStream ois = null;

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

        }
        catch(Exception e){
            e.printStackTrace();
        }

        finally {
            try{
                if (ois != null) ois.close();ois.close();
            }
            catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}