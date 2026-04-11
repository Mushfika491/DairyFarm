package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.AppLauncherClass;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

public class ModifyMilkSubmittedDataSecondController
{
    @javafx.fxml.FXML
    private TextArea outputTextArea;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private ComboBox<String> milkTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker supplyDateDatePicker;
    @javafx.fxml.FXML
    private Label errorMessageLabel;
    @javafx.fxml.FXML
    private Label successMessageLabel;
    @javafx.fxml.FXML
    private TextField milkQuantityTextField;

    MilkSubmission milkSubmissionToUpdate;
    ObservableList<MilkSubmission> milkSubmissionsList2 = FXCollections.observableArrayList();


    @javafx.fxml.FXML
    public void initialize() {
        milkTypeComboBox.getItems().addAll("Cow", "Buffalo", "Goat");
    }

    public void errorAlert(String alertContent){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error!!!!");
        alert.setContentText(alertContent);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void updateButtonOnAction(ActionEvent actionEvent) {
        String milkType;
        double quantity;
        LocalDate supplyDate;
        boolean flag = true;
        milkType = milkTypeComboBox.getValue();
        quantity = Double.parseDouble(milkQuantityTextField.getText());
        supplyDate = supplyDateDatePicker.getValue();

        //Validation
        if (milkType.isBlank()){
            flag = false;
            this.errorAlert("Please select a Milk Type.");
        }
        if (quantity < 1){
            flag = false;
            this.errorAlert("Milk Quantity must be greater than 0.");
        }
        if(Double.toString(quantity).isBlank()){
            flag = false;
            this.errorAlert("Milk Quantity is required.");
        }
        if (supplyDate == null){
            flag = false;
            this.errorAlert("Please select a valid Supply Date");
        }
        if (supplyDate.isAfter(LocalDate.now())){
            flag = false;
            this.errorAlert("The Supply Date cannot be a future date.");
        }

        if (flag){
            milkSubmissionsList2 = GenericFileManager.readAll(MilkSubmission.class, "milkSubmission.bin");

            for (MilkSubmission milkSubmission : milkSubmissionsList2){
                if (Objects.equals(milkSubmission.getMilkId(), milkSubmissionToUpdate.getMilkId())){
                    MilkSubmission updatedMilkSubmission = new MilkSubmission( milkSubmission.getSubmissionId(),
                            milkSubmission.getMilkId(), milkType,  quantity, milkSubmission.getStatus(),  supplyDate);
                    milkSubmissionsList2.remove(milkSubmission);
                    milkSubmissionsList2.add(updatedMilkSubmission);
                    outputTextArea.setText(updatedMilkSubmission.toString());
                    break;
                }
            }

            GenericFileManager.writeAll(milkSubmissionsList2,"milkSubmission.bin");
            GenericFileManager.writeAll(milkSubmissionsList2,"milkSubmission.txt");
            successMessageLabel.setText("Milk Submission information updated successfully.");
        }

        else {
            errorMessageLabel.setText("Milk Submission information update failed.");
        }
    }



    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppLauncherClass.class.getResource("mushfika/DairyFarmer/ModifySubmittedData.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setTitle("DairyFarm");
        stage.setScene(scene);
        stage.show();
    }


    public void setMilkSubmissionInfo(){
        milkQuantityTextField.setText(Double.toString(milkSubmissionToUpdate.getQuantity()));
        supplyDateDatePicker.setValue(milkSubmissionToUpdate.getSupplyDate());
        milkTypeComboBox.setValue(milkSubmissionToUpdate.getMilkType());
    }

}