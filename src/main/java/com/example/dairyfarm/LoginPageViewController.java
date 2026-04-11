package com.example.dairyfarm;

import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.OperationManager.OperationManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

    ObservableList<DairyFarmer> farmerList = FXCollections.observableArrayList();
    ObservableList<OperationManager> opManagerList =  FXCollections.observableArrayList();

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
                farmerList = GenericFileManager.readAll(DairyFarmer.class, "farmer.bin");
                try{
                    for (DairyFarmer df : farmerList){
                        if (df.getId().equals(id) && (df.getPassword().equals(password))){
                            FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/DairyFarmer/DairyFarmerDashboard.fxml"));
                            Scene scene = new Scene(fxmlLoader.load());
                            Stage stage = (Stage) loginButton.getScene().getWindow();
                            stage.setTitle("DairyFarm");
                            stage.setScene(scene);
                            stage.show();
                        }
                    }
                }
                catch (Exception e){
                    e.printStackTrace();
                }

                //Dairy Farmer
            }

            if (id.length() == 4){
                // Operation manager
//                opManagerList = GenericFileManager.readAll(OperationManager.class,);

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