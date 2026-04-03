package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.time.LocalDate;

public class RegisterNewFarmerController
{
    @javafx.fxml.FXML
    private TextField phoneNoTextField;
    @javafx.fxml.FXML
    private TextField emailTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private RadioButton femaleRadioButton;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> AssignedRateComboxBox;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private TextArea outputTextArea;
    @javafx.fxml.FXML
    private RadioButton maleRadioButton;
    @javafx.fxml.FXML
    private RadioButton othersRadioButton;
    @javafx.fxml.FXML
    private DatePicker dobDatePicker;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private PasswordField pwPasswordField;

    Alert alert;
    ObservableList<DairyFarmer> farmerList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Active", "Inactive", "Pending");
        AssignedRateComboxBox.getItems().addAll("Standard", "Premium", "Gold");
    }

    @javafx.fxml.FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
        String name, email, phoneNo, address, gender = null, password, status, assignedRate;
        LocalDate dob;
        boolean flag = true;
        name = nameTextField.getText();
        email = emailTextField.getText();
        phoneNo = phoneNoTextField.getText();
        address = addressTextArea.getText();
        password = pwPasswordField.getText();
        dob = dobDatePicker.getValue();
        status = statusComboBox.getValue();
        assignedRate = AssignedRateComboxBox.getValue();

        if (maleRadioButton.isSelected()){gender = "Male";}
        else if (femaleRadioButton.isSelected()){gender = "Female";}
        else if (othersRadioButton.isSelected()){gender = "Others";}

        if (name.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Name");
            alert.showAndWait();
        }
        if (email.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Email");
            alert.showAndWait();
        }
        if (phoneNo.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Phone Number");
            alert.showAndWait();
        }
        if (address.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Address");
            alert.showAndWait();
        }
        if (gender.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Select Gender");
            alert.showAndWait();
        }
        if (password.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Password");
            alert.showAndWait();
        }

        if (dob == null){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Enter Date of Birth");
            alert.showAndWait();
        }

        if (password.length() < 4){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Password length must greater than 3");
            alert.showAndWait();
        }

        if (status.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Select Farmer Status");
            alert.showAndWait();
        }

        if (assignedRate.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Select Assigned Rate Category");
            alert.showAndWait();
        }

        if (flag){
            DairyFarmer dairyFarmer = new DairyFarmer(name, phoneNo, email, address, gender, password, dob, status, assignedRate);
            farmerList.add(dairyFarmer);
            outputTextArea.setText(dairyFarmer.toString());

            //

        }

    }
}