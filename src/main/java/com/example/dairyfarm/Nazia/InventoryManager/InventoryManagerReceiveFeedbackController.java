package com.example.dairyfarm.Nazia.InventoryManager;

import com.example.dairyfarm.Nazia.Retailer.Feedback;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

public class InventoryManagerReceiveFeedbackController
{
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> feedbackTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Feedback, String> ratiingTableColumn;
    @javafx.fxml.FXML
    private TableView<Feedback> retailerFeedbackTableView;

    @javafx.fxml.FXML
    public void initialize() {

        feedbackTableColumn.setCellValueFactory(new PropertyValueFactory<Feedback, String>("feedback"));
        ratiingTableColumn.setCellValueFactory(new PropertyValueFactory<Feedback, String>("rate"));

    }

    @javafx.fxml.FXML
    public void homeButtonOnAction(ActionEvent actionEvent) throws IOException {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("InventoryManagerDashboardController.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void loadFeedbacksButtonOnAction(ActionEvent actionEvent) {

        retailerFeedbackTableView.getItems().clear();

        File f = new File("feedback.bin");
        FileInputStream fis;
        ObjectInputStream ois;

        try {

            fis = new FileInputStream(f);
            ois = new ObjectInputStream(fis);

            while(true) {

                try {

                    Feedback feedback = (Feedback) ois.readObject();
                    retailerFeedbackTableView.getItems().add(feedback);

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
}