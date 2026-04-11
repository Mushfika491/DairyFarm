package com.example.dairyfarm.Nazia.Retailer;

import com.example.dairyfarm.Nazia.InventoryManager.InventoryManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class RetailerMyOrderController
{
    @javafx.fxml.FXML
    private Label totalPriceLabel;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Float> myOrderPriceTableColumn;
    @javafx.fxml.FXML
    private TableView<InventoryManager> myOrderTableView;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> myOrderMilkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, LocalDate> myOrderExpiryDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> myOrderProductNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Integer> myOrderQuantityTableColumn;

    @javafx.fxml.FXML
    public void initialize() {

        myOrderProductNameTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("productName"));
        myOrderMilkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("milkType"));
        myOrderQuantityTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Integer>("quantity"));
        myOrderPriceTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Float>("price"));
        myOrderExpiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, LocalDate>("expiryDate"));

    }

    @javafx.fxml.FXML
    public void loadOrderedProductsFromCartButtonOnAction(ActionEvent actionEvent) {

        myOrderTableView.getItems().clear();


        File f = new File("cart.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();
                    myOrderTableView.getItems().add(inventory);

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


        float total = 0;

        for (InventoryManager product : myOrderTableView.getItems()) {
            total += product.getPrice();
        }

        totalPriceLabel.setText("Total Price: " + total + "BDT");



    }

    @javafx.fxml.FXML
    public void deleteOrderedItemButtonOnAction(ActionEvent actionEvent) {

        InventoryManager selectedProduct = myOrderTableView.getSelectionModel().getSelectedItem();
        myOrderTableView.getItems().remove(selectedProduct);

        FileOutputStream fos;
        ObjectOutputStream oos;

        try{
            fos = new FileOutputStream("cart.bin");
            oos = new ObjectOutputStream(fos);

            for(InventoryManager cart: myOrderTableView.getItems()){
                oos.writeObject(cart);
            }
            oos.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        float total = 0;

        for (InventoryManager product : myOrderTableView.getItems()) {
            total += product.getPrice();
        }

        totalPriceLabel.setText("Total Price: " + total + "BDT");


        popUpAlert("Ordered Item Deleted.");

    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("RetailerDashboard.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    public void popUpAlert(String s) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText(s);
        a.showAndWait();
    }

}