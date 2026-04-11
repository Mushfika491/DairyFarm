package com.example.dairyfarm.Nazia.InventoryManager;

import com.example.dairyfarm.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class InventoryManagerStocksController
{
    @javafx.fxml.FXML
    private TextField enterProductNameTextField;
    @javafx.fxml.FXML
    private TableView<InventoryManager> stocksTableView;
    @javafx.fxml.FXML
    private TextField enterProductIdTextField;
    @javafx.fxml.FXML
    private TextField enterQuantityTextField;
    @javafx.fxml.FXML
    private TextField searchTextField;
    @javafx.fxml.FXML
    private DatePicker enterExpiryDateDatePicker;
    @javafx.fxml.FXML
    private DatePicker filterExpiryDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, Integer> productIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, String> productNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, DatePicker> expiryDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> milkTypeComboBox;
    @javafx.fxml.FXML
    private TextField pricePerProductTextField;
    @javafx.fxml.FXML
    private TableColumn<InventoryManager, Float> priceTableColumn;

    @javafx.fxml.FXML
    public void initialize() {

        milkTypeComboBox.getItems().addAll("Cow", "Buffalo", "Goat");

        productIdTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, Integer>("productId"));
        productNameTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, String>("productName"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, Integer>("quantity"));
        expiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, DatePicker>("expiryDate"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, String>("milkType"));
        priceTableColumn.setCellValueFactory(new PropertyValueFactory<InventoryManager, Float>("price"));


    }

    @javafx.fxml.FXML
    public void addNewProductButtonOnAction(ActionEvent actionEvent) {

        if (enterProductNameTextField.getText().isEmpty() && milkTypeComboBox.getValue()==null && enterProductIdTextField.getText().isEmpty() && enterQuantityTextField.getText().isEmpty() && enterExpiryDateDatePicker.getValue()==null && pricePerProductTextField.getText().isEmpty()){
            errorAlert("All information must be filled.");
            return;
        }
        if (enterExpiryDateDatePicker.getValue().equals(LocalDate.now())){
            errorAlert("This product expires today, cannot be added.");
            return;
        }
        if (enterExpiryDateDatePicker.getValue().isBefore(LocalDate.now())){
            errorAlert("This product is Expired.");
        }

        String productName = enterProductNameTextField.getText();
        String milkType = milkTypeComboBox.getValue();
        int productId = Integer.parseInt(enterProductIdTextField.getText());
        int quantity = Integer.parseInt(enterQuantityTextField.getText());
        LocalDate expiryDate = enterExpiryDateDatePicker.getValue();
        float price = Integer.parseInt(pricePerProductTextField.getText());



        InventoryManager inventory = new InventoryManager(productName, milkType, productId, quantity, expiryDate, price);

        File f = new File("inventory.bin");

        FileOutputStream fos;
        ObjectOutputStream oos;

        try{
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }


            oos.writeObject(inventory);
            oos.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }




        popUpAlert("New Product Added.");
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {

        stocksTableView.getItems().clear();

        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();

                    if (searchTextField.getText().equals(inventory.getProductName())){
                        stocksTableView.getItems().add(inventory);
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
    public void filterButtonOnAction(ActionEvent actionEvent) {

        stocksTableView.getItems().clear();

        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();

                    if (filterExpiryDateDatePicker.getValue().equals(inventory.getExpiryDate())){
                        stocksTableView.getItems().add(inventory);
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
    public void loadProductButtonOnAction(ActionEvent actionEvent) {

        stocksTableView.getItems().clear();

        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();
                    stocksTableView.getItems().add(inventory);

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
    public void homeButtonOnAction(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("InventoryManagerDashboardController.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    }

    public void errorAlert(String s) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(s);
        a.showAndWait();
    }

    public void popUpAlert(String s) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setContentText(s);
        a.showAndWait();
    }


}