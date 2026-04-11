package com.example.dairyfarm.Nazia.Retailer;

import com.example.dairyfarm.Nazia.InventoryManager.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class RetailerFeedbackController
{
    @javafx.fxml.FXML
    private TextArea feedbackTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> rateComboBox;

    @javafx.fxml.FXML
    public void initialize() {

        rateComboBox.getItems().addAll("1 Star", "2 Star", "3 Star", "4 Star", "5 Star");


    }

    @javafx.fxml.FXML
    public void submitFeedbackButtonOnAction(ActionEvent actionEvent) {

        Feedback feedback = new Feedback(feedbackTextArea.getText(), rateComboBox.getValue());

        File f = new File("feedback.bin");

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


            oos.writeObject(feedback);
            oos.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }

        feedbackTextArea.clear();
        rateComboBox.setValue(null);


        popUpAlert("Feedback Sent.");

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