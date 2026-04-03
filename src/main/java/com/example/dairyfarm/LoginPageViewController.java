package com.example.dairyfarm;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginPageViewController
{
    @javafx.fxml.FXML
    private Label passwordErrorLabel;
    @javafx.fxml.FXML
    private Label userIdErrorLabel;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private PasswordField pwPasswordField;
    @javafx.fxml.FXML
    private Button loginButton;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void createAccountButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("CreateAccount.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) loginButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void logInButtonOnAction(ActionEvent actionEvent) {
        userIdErrorLabel.setText(null);
        passwordErrorLabel.setText(null);

        Alert alert ;
        String id, password;
        boolean flag = true;
        id = userIdTextField.getText();
        password = pwPasswordField.getText();

        if (id.isBlank()) {
            flag = false;
            userIdErrorLabel.setText("Enter User Id");
        }

        if (password.isBlank()){
            flag = false;
            passwordErrorLabel.setText("Enter Password");
        }

        if (flag) {
            if (id.length() == 7) {
                //Dairy Farmer
            }

            if (id.length() == 4){
                // Operation manager
            }
        }

        else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Alert");
            alert.setContentText("User-Id and Password combination failed ");
            alert.showAndWait();
        }


    }
}