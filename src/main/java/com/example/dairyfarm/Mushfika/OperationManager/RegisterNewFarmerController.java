package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.AppendableObjectOutputStream;
import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.io.*;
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
    private ToggleGroup tg;

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Active", "Inactive", "Pending");
        AssignedRateComboxBox.getItems().addAll("Standard", "Premium", "Gold");
    }

    @javafx.fxml.FXML
    public void registerButtonOnAction(ActionEvent actionEvent) {
        successMessageLabel.setText(null);
        errorMessageLabel.setText(null);
        outputTextArea.setText(null);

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
            alert.setContentText("Please enter Password");
            alert.showAndWait();
        }

        if ((dob == null) || (dob.getYear() > 2008)){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please select a valid date of birth");
            alert.showAndWait();
        }

        if (password.length() < 4){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Password length can't be smaller than 4");
            alert.showAndWait();
        }

        if (status.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Pleas select Farmer Status");
            alert.showAndWait();
        }

        if (assignedRate.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Please select an assigned rate category");
            alert.showAndWait();
        }

        if (flag){
            DairyFarmer dairyFarmer = new DairyFarmer(name, phoneNo, email, address, gender, password, dob, status, assignedRate);
            farmerList.add(dairyFarmer);
            outputTextArea.setText(dairyFarmer.toString());

            File file1 = new File("farmer.bin");
            File file2 = new File("farmer.txt");
            FileOutputStream fos;
            ObjectOutputStream oos = null;

            FileWriter fw = null;
            try{
                if (file1.exists()) {
                    fos = new FileOutputStream(file1, true);
                    oos = new AppendableObjectOutputStream(fos);

                }
                else {
                    fos = new FileOutputStream(file1);
                    oos = new ObjectOutputStream(fos);
                }
                oos.writeObject(dairyFarmer);


                //for text file
                fw = new FileWriter(file2,true);
                fw.write(dairyFarmer.toString() + "\n\n");

            }
            catch (Exception e){
                e.printStackTrace();
            }

            finally {
                try{
                    oos.close();
                    fw.close();
                }
                catch(Exception e){
                    e.printStackTrace();
                }
            }

            successMessageLabel.setText("Farmer registered successfully.");

            nameTextField.setText(null);
            emailTextField.setText(null);
            phoneNoTextField.setText(null);
            addressTextArea.setText(null);
            tg.selectToggle(null);
            dobDatePicker.setValue(null);
            pwPasswordField.clear();
            statusComboBox.setValue(null);
            AssignedRateComboxBox.setValue(null);
        }
        else{errorMessageLabel.setText("Farmer registration failed");}

    }
}