package com.example.dairyfarm.Mushfika.OperationManager;

import com.example.dairyfarm.AppLauncherClass;
import com.example.dairyfarm.Mushfika.DairyFarmer.DairyFarmer;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javax.imageio.IIOException;
import java.io.IOException;

public class UpdateDairyFarmerInfoController
{
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> idTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> emailTableColumn;
    @javafx.fxml.FXML
    private TableView<DairyFarmer> farmerListTableView;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> nameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> addressTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> assignedRateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DairyFarmer, String> phoneNoTableColumn;

    ObservableList<DairyFarmer> farmerList = FXCollections.observableArrayList();
    @javafx.fxml.FXML
    private Button updateButton;
    @javafx.fxml.FXML
    private AnchorPane mainPane1;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private Label successMessageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        nameTableColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        idTableColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        phoneNoTableColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNo"));
        emailTableColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        addressTableColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("farmerStatus"));
        assignedRateTableColumn.setCellValueFactory(new PropertyValueFactory<>("assignedRateCategory"));

    }

    @javafx.fxml.FXML
    public void updateButtonOnAction(ActionEvent actionEvent) throws IOException {
        DairyFarmer selectedFarmer = farmerListTableView.getSelectionModel().getSelectedItem();

        if (selectedFarmer == null) {
            errorMessageLabel.setText("Please select a farmer first");
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/OperationManager/UpdateDairyFarmerInfoSecond.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        UpdateDairyFarmerInfoSecondController nextController = fxmlLoader.getController();
        nextController.dairyFarmerToUpdate = selectedFarmer;
        nextController.setFarmerInfo();

        Stage stage = (Stage) updateButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();

    }

    @javafx.fxml.FXML
    public void loadTableButtonOnAction(ActionEvent actionEvent) {
        farmerListTableView.getItems().clear();

        farmerList = GenericFileManager.readAll(DairyFarmer.class, "farmer.bin");
        farmerListTableView.getItems().addAll(farmerList);

    }
}