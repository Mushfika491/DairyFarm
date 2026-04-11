package com.example.dairyfarm.Mushfika.DairyFarmer;

import com.example.dairyfarm.AppendableObjectOutputStream;
import com.example.dairyfarm.Mushfika.GenericFileManager;
import com.example.dairyfarm.Mushfika.MilkSubmission;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.Locale;

public class SubmitDairyMilkSupplyInfoController
{
    @javafx.fxml.FXML
    private TextField milkQuantityTextField;
    @javafx.fxml.FXML
    private ComboBox<String> milkTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker supplyDateDatePicker;
    @javafx.fxml.FXML
    private Label successMessagelabel;
    @javafx.fxml.FXML
    private Label errorMessagelabel;
    @javafx.fxml.FXML
    private TextArea outputLabel;

    ObservableList<MilkSubmission> milkSubmissionList = FXCollections.observableArrayList();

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
    public void submitButtonOnAction(ActionEvent actionEvent) {
        outputLabel.setText(null);
        successMessagelabel.setText(null);
        errorMessagelabel.setText(null);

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
            MilkSubmission milkSubmission = new MilkSubmission( milkType,  quantity,  supplyDate);
            milkSubmissionList.add(milkSubmission);

            File file1 = new File("milkSubmission.bin");
            File file2 = new File("milkSubmission.txt");

            FileOutputStream fos ;
            ObjectOutputStream oos = null;
            FileWriter fw = null;

            try{
                if (file1.exists()){
                    fos = new FileOutputStream(file1,true);
                    oos = new AppendableObjectOutputStream(fos);
                }
                else {
                    fos = new FileOutputStream(file1);
                    oos = new ObjectOutputStream(fos);
                }
                oos.writeObject(milkSubmission);

                fw = new FileWriter(file2, true);
                fw.write(milkSubmission.toString() + "\n\n");
            }
            catch (Exception e){
                e.printStackTrace();
            }
            finally {
                try{
                    oos.close();
                    fw.close();
                }
                catch (Exception e){e.printStackTrace();}
            }
//            GenericFileManager.append(milkSubmissionList, "milkSubmission");
//            GenericFileManager.append(milkSubmission,"milkSubmission.bin" );
//            GenericFileManager.append(milkSubmission,"milkSubmission.txt" );
            successMessagelabel.setText("Milk submission recorded successfully.");

            milkTypeComboBox.setValue(null);
            supplyDateDatePicker.setValue(null);
            milkQuantityTextField.setText(null);

        }
        else{
            errorMessagelabel.setText("Milk submission record failed.");
        }
    }



    @javafx.fxml.FXML
    public void ViewInfoButtonOnAction(ActionEvent actionEvent) {
        if (!milkSubmissionList.isEmpty()) {
            MilkSubmission lastItem = milkSubmissionList.getLast();
            outputLabel.setText(lastItem.toString());
        }
        else {
            errorMessagelabel.setText("No milk submission recorder yet");
        }
    }
}