package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.AppLauncherClass;
import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class UpdateDairyFarmerInfoSecondController
{
    @javafx.fxml.FXML
    private TextField phoneNoTextField;
    @javafx.fxml.FXML
    private PasswordField pwPasswordField;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TextField emailTextField;
    @javafx.fxml.FXML
    private ComboBox<String> assignedRateComboxBox;
    @javafx.fxml.FXML
    private TextArea outputTextArea;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    @javafx.fxml.FXML
    private AnchorPane mainPane;
    @javafx.fxml.FXML
    private Button backButton;

    DairyFarmer dairyFarmerToUpdate;
    DairyFarmer tempFarmerObject;
    ObservableList<DairyFarmer> farmerList2 = FXCollections.observableArrayList();


    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Active", "Inactive", "Pending");
        assignedRateComboxBox.getItems().addAll("Standard", "Premium", "Gold");
    }

    @javafx.fxml.FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
        successMessageLabel.setText(null);
        errorMessageLabel.setText(null);
        outputTextArea.setText(null);

        String name,  phoneNo,  email,  address,  password, farmerStatus,  assignedRateCategory;

        boolean flag = true;
        Alert alert;

        name = nameTextField.getText();
        phoneNo =  phoneNoTextField.getText();
        email = emailTextField.getText();
        address = addressTextArea.getText();
        password = pwPasswordField.getText();
        farmerStatus = statusComboBox.getValue();
        assignedRateCategory = assignedRateComboxBox.getValue();

        //        VALIDATION
        if (name.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Full name is required");
            alert.showAndWait();
        }
        if (email.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Email address is required");
            alert.showAndWait();
        }

        if ((!email.contains("@")) || (!email.contains("."))){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please enter a valid email address");
            alert.showAndWait();
        }


        if (phoneNo.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Phone number is required");
            alert.showAndWait();
        }

        if (phoneNo.length() != 11){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please enter 11 digit phone number");
            alert.showAndWait();
        }

        if (address.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Address is required");
            alert.showAndWait();
        }

        if (password.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please enter Password");
            alert.showAndWait();
        }

        if (password.length() < 4){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Password length can't be smaller than 4");
            alert.showAndWait();
        }
        if (farmerStatus.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Pleas select Farmer Status");
            alert.showAndWait();
        }
        if (assignedRateCategory.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please select an assigned rate category");
            alert.showAndWait();
        }

        if (flag) {
            farmerList2 = GenericFileManager.readAll(DairyFarmer.class, "farmer.bin");

            for (DairyFarmer farmer : farmerList2){
                if (farmer.getName().equals(dairyFarmerToUpdate.getName())){
                    DairyFarmer updatedFarmer = new DairyFarmer(farmer.getId(), name,  phoneNo,
                            email,  address,  farmer.getGender(),  password,  farmer.getDob(),
                            farmerStatus,  farmer.getBackAccountNumber(),  assignedRateCategory);

                    outputTextArea.setText(updatedFarmer.toString());
                    farmerList2.remove(farmer);
                    farmerList2.add(updatedFarmer);
                    break;

                }
            }

            GenericFileManager.writeAll(farmerList2, "farmer.bin");
            GenericFileManager.writeAll(farmerList2, "farmer.txt");
            successMessageLabel.setText("Farmer operational information updated successfully.");

        }
        else {errorMessageLabel.setText("Farmer operational information update failed.");}
    }

    public void setFarmerInfo(){
        nameTextField.setText(dairyFarmerToUpdate.getName());
        emailTextField.setText(dairyFarmerToUpdate.getEmail());
        phoneNoTextField.setText(dairyFarmerToUpdate.getPhoneNo());
        addressTextArea.setText(dairyFarmerToUpdate.getAddress());
        pwPasswordField.setText(dairyFarmerToUpdate.getPassword());
        statusComboBox.setValue(dairyFarmerToUpdate.getFarmerStatus());
        assignedRateComboxBox.setValue(dairyFarmerToUpdate.getAssignedRateCategory());

     }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/OperationManager/UpdateDairyFarmerInfo.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();

    }
}