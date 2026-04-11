package com.example.dairyfarm.Nazia.Retailer;

import com.example.dairyfarm.Nazia.InventoryManager.AppendableObjectOutputStream;
import com.example.dairyfarm.Nazia.InventoryManager.InventoryManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class RetailerMarketplaceController
{
    @javafx.fxml.FXML
    private Label orderSuccessfulLabel;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> milkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> cartMilkTypeTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> cartProductNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, String> productNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Float> priceTableColumn;
    @javafx.fxml.FXML
    private TableView<InventoryManager> marketplaceTableView;
    @javafx.fxml.FXML
    private TableView<InventoryManager> cartTableView;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Integer> cartQuantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, Float> cartPriceTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Retailer, LocalDate> expiryDateTableColumn;
    @javafx.fxml.FXML
    private TextField searchProductNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> filterMilkTypeComboBox;
    @javafx.fxml.FXML
    private Label totalPriceLabel;
    @javafx.fxml.FXML
    private TableColumn<Retailer, LocalDate> cartExpiryDateTableColumn;

    @javafx.fxml.FXML
    public void initialize() {

        productNameTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("productName"));
        milkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("milkType"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Integer>("quantity"));
        expiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, LocalDate>("expiryDate"));
        priceTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Float>("price"));

        filterMilkTypeComboBox.getItems().addAll("Cow", "Buffalo", "Goat");

        //cart
        cartProductNameTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("productName"));
        cartMilkTypeTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, String>("milkType"));
        cartQuantityTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Integer>("quantity"));
        cartPriceTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, Float>("price"));
        cartExpiryDateTableColumn.setCellValueFactory(new PropertyValueFactory<Retailer, LocalDate>("expiryDate"));


    }

    @javafx.fxml.FXML
    public void loadProductButtonOnAction(ActionEvent actionEvent) {

        marketplaceTableView.getItems().clear();


        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();
                    marketplaceTableView.getItems().add(inventory);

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
    public void addToCartButtonOnAction(ActionEvent actionEvent) {

        InventoryManager selectedProduct = marketplaceTableView.getSelectionModel().getSelectedItem();
        cartTableView.getItems().add((selectedProduct));


        float total = 0;

        for (InventoryManager product : cartTableView.getItems()) {
            total += product.getPrice();
        }

        totalPriceLabel.setText("Total Price: " + total + "BDT");



    }

    @javafx.fxml.FXML
    public void confirmOrderButtonOnAction(ActionEvent actionEvent) {

        InventoryManager selectedProduct = marketplaceTableView.getSelectionModel().getSelectedItem();
        marketplaceTableView.getItems().remove(selectedProduct);

        FileOutputStream fos;
        ObjectOutputStream oos;

        try{
            fos = new FileOutputStream("inventory.bin");
            oos = new ObjectOutputStream(fos);

            for(InventoryManager U1inventory: marketplaceTableView.getItems()){
                oos.writeObject(U1inventory);
            }
            oos.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }



        File f = new File("cart.bin");

        FileOutputStream fos1;
        ObjectOutputStream oos1;


        try{
            if (f.exists()) {
                fos1 = new FileOutputStream(f, true);
                oos1 = new AppendableObjectOutputStream(fos1);
            }
            else {
                fos1 = new FileOutputStream(f);
                oos1 = new ObjectOutputStream(fos1);
            }
            for (InventoryManager item : cartTableView.getItems()) {
                oos1.writeObject(item);
            }

            oos1.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }

        cartTableView.getItems().clear();


        popUpAlert("Order Confirmed.");

    }

    @javafx.fxml.FXML
    public void filterButtonOnAction(ActionEvent actionEvent) {
        marketplaceTableView.getItems().clear();

        if (searchProductNameTextField.getText().isEmpty()){
            errorAlert("Enter product name to search");
        }


        File f = new File("inventory.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    InventoryManager inventory = (InventoryManager) ois.readObject();

                    if (searchProductNameTextField.getText().equals(inventory.getProductName())){
                        marketplaceTableView.getItems().add(inventory);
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
    public void homeButtonOnAction(ActionEvent actionEvent) throws IOException {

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