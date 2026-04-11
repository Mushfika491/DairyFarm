package com.example.dairyfarm.Nazia.InventoryManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class InventoryManagerDamagedProductController
{
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, String> productNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, Integer> productIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, LocalDate> expiryDateTableColumn;
    @javafx.fxml.FXML
    private TableView<InventoryManager> damagedProductTableView;

    @javafx.fxml.FXML
    public void initialize() {

        productIdTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, Integer>("productId"));
        productNameTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, String>("productName"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, Integer>("quantity"));
        expiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, LocalDate>("expiryDate"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, String>("milkType"));

    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) throws IOException {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("InventoryManagerDashboardController.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void loadProductButtonOnAction(ActionEvent actionEvent) {

        damagedProductTableView.getItems().clear();

        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();

                    if(inventory.getExpiryDate().isBefore(LocalDate.now())){
                        damagedProductTableView.getItems().add(inventory);
                    }
                    if(inventory.getExpiryDate().isEqual(LocalDate.now())){
                        damagedProductTableView.getItems().add(inventory);
                    }

                }

                catch (EOFException e){
                    break;
                }
            }

            ois.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void deleteProductButtonOnAction(ActionEvent actionEvent) {

        InventoryManager selectedProduct = damagedProductTableView.getSelectionModel().getSelectedItem();
        damagedProductTableView.getItems().remove(selectedProduct);

        FileOutputStream fos;
        ObjectOutputStream oos;

        try{
            fos = new FileOutputStream("inventory.bin");
            oos = new ObjectOutputStream(fos);

            for(InventoryManager U1inventory: damagedProductTableView.getItems()){
                oos.writeObject(U1inventory);
            }
            oos.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        popUpAlert("Product Deleted.");

    }

    public void popUpAlert(String s) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText(s);
        a.showAndWait();
    }

}