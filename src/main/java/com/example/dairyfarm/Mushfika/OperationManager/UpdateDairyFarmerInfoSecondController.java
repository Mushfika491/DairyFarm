package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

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

    DairyFarmer dairyFarmerToUpdate;

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Active", "Inactive", "Pending");
        assignedRateComboxBox.getItems().addAll("Standard", "Premium", "Gold");
    }

    @javafx.fxml.FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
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
}