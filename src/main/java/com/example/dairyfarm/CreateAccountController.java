package com.example.dairyfarm;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class CreateAccountController
{
    @javafx.fxml.FXML
    private ComboBox<String> userTypeComboBox;
    @javafx.fxml.FXML
    private TextField phoneNoTextField;
    @javafx.fxml.FXML
    private PasswordField passPasswordField;
    @javafx.fxml.FXML
    private RadioButton femaleRadioButton;
    @javafx.fxml.FXML
    private TextField emailTextField;
    @javafx.fxml.FXML
    private TextArea outputTextArea;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private RadioButton maleRadioButton;
    @javafx.fxml.FXML
    private RadioButton othersRadioButton;
    @javafx.fxml.FXML
    private DatePicker dobDatePicker;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private ToggleGroup tg;
    
    ObservableList<DairyFarmer> farmerList = FXCollections.observableArrayList() ;
    Alert alert ;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private Button goBackToLoginPageButton;

    @javafx.fxml.FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Dairy Farmer", "Operation Manager", "Accountant", "Quality control officer"," Production Manager","Transport Officer"," Inventory Manager", "Retailer");
    }

    @javafx.fxml.FXML
    public void createAccountButtonOnAction(ActionEvent actionEvent) {
        successMessageLabel.setText(null);
        errorMessageLabel.setText(null);
        outputTextArea.setText(null);
        String name, email, phonNo, address, gender = null, password, type;
        LocalDate dob;
        boolean flag = true;
        name = nameTextField.getText();
        email = emailTextField.getText();
        phonNo = phoneNoTextField.getText();
        address = addressTextArea.getText();
        password = passPasswordField.getText();
        type = userTypeComboBox.getValue();
        dob = dobDatePicker.getValue();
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
        if (phonNo.isBlank()){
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
        if (type.isBlank()){
            flag = false;
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("Select User Type");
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

        if (flag){

            if (type == "Dairy Farmer") {
                DairyFarmer dairyFarmer = new DairyFarmer(name, phonNo, email, address, gender, password, dob);
                farmerList.add(dairyFarmer);

                File file1 = new File("farmer.bin");
                File file2 = new File("farmer.txt");
                FileOutputStream fos;
                ObjectOutputStream oos;

                try {
                    if (file1.exists()){
                        fos = new FileOutputStream(file1, true);
                        oos = new ObjectOutputStream(fos);
                    }
                    else {
                        fos = new FileOutputStream(file1);
                        oos = new ObjectOutputStream(fos);
                    }
                    oos.writeObject(dairyFarmer);
                    oos.close();

                    //for text file
                    FileWriter fw = new FileWriter(file2,true);
                    fw.write(dairyFarmer.toString() + "\n\n");
                    fw.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }


                successMessageLabel.setText("Account Created Successfully");
                outputTextArea.setText(dairyFarmer.toString());

                nameTextField.setText(null);
                emailTextField.setText(null);
                phoneNoTextField.setText(null);
                addressTextArea.setText(null);
                tg.selectToggle(null);
                dobDatePicker.setValue(null);
                passPasswordField.clear();
                userTypeComboBox.setValue(null);

            } else if (type.equals("Operation Manager")) {


            }
        }

        else {errorMessageLabel.setText("Account Creation Failed");}


    }

    @javafx.fxml.FXML
    public void goBackToLoginPageButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("LoginPageView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) goBackToLoginPageButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();
    }
}